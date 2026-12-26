package com.vknxworks.mapsctrl.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.IOException
import java.net.HttpURLConnection
import java.net.InetAddress
import java.net.ServerSocket
import java.net.Socket
import java.net.SocketTimeoutException
import java.net.URL
import java.util.concurrent.CopyOnWriteArrayList
import java.util.concurrent.atomic.AtomicInteger
import kotlin.concurrent.thread

/** A message goes out once, whatever the server does with its connections. */
class SendOnceTest {
    /** Ends a connection after [idleMs] without a request; with [silent] it takes a message and hangs up without an answer. */
    private class Server(val idleMs: Int, val silent: Boolean = false) : AutoCloseable {
        val messages = CopyOnWriteArrayList<String>()
        val connections = AtomicInteger()
        private val socket = ServerSocket(0, 50, InetAddress.getByName("127.0.0.1"))
        val url = URL("http://127.0.0.1:${socket.localPort}/topic")

        init {
            thread(isDaemon = true) { runCatching { while (true) { val s = socket.accept(); connections.incrementAndGet(); thread(isDaemon = true) { runCatching { serve(s) } } } } }
        }

        private fun serve(s: Socket) = s.use {
            val input = s.getInputStream().buffered()
            while (true) {
                s.soTimeout = idleMs
                val head = StringBuilder()
                try {
                    while (!head.endsWith("\r\n\r\n")) { val b = input.read(); if (b < 0) return@use; head.append(b.toChar()) }
                } catch (_: SocketTimeoutException) {
                    return@use
                }
                s.soTimeout = 5000
                val length = Regex("(?i)content-length: (\\d+)").find(head)!!.groupValues[1].toInt()
                messages += String(input.readNBytes(length), Charsets.UTF_8)
                if (silent) return@use
                s.getOutputStream().apply { write("HTTP/1.1 200 OK\r\nContent-Type: application/json\r\nContent-Length: 2\r\n\r\n{}".toByteArray()); flush() }
            }
        }

        override fun close() = socket.close()
    }

    private fun send(server: Server, text: String) = Http.sendText(server.url.openConnection() as HttpURLConnection, text, mapOf("Tags" to "round_pushpin"))

    @Test fun `a server that closes idle connections gets every message once`() = Server(idleMs = 200).use { server ->
        repeat(3) { n ->
            assertEquals(200, send(server, "message $n"))
            Thread.sleep(500)
        }
        assertEquals(listOf("message 0", "message 1", "message 2"), server.messages.toList())
    }

    @Test fun `every message has a connection of its own`() = Server(idleMs = 5000).use { server ->
        repeat(3) { send(server, "message $it") }
        assertEquals(3, server.messages.size)
        assertEquals(3, server.connections.get())
    }

    @Test fun `without an answer the message isn't sent again`() = Server(idleMs = 5000, silent = true).use { server ->
        val failed = runCatching { send(server, "once") }.exceptionOrNull()
        assertTrue("$failed", failed is IOException)
        Thread.sleep(300)
        assertEquals(listOf("once"), server.messages.toList())
    }
}
