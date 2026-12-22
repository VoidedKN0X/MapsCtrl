package com.vknxworks.mapsctrl.search

import java.time.DayOfWeek
import java.time.LocalDate
import java.time.LocalDateTime

/**
 * Reads the common forms of OpenStreetMap's `opening_hours` tag, offline, to tell whether a place is open at a
 * given moment. Pure logic, unit-tested.
 *
 * Understood: `24/7`; rules separated by `;` where a later rule replaces an earlier one for its days; extra rules
 * after `, ` that add to a day; weekdays and ranges (`Mo-Fr`, `Sa,Su`, `Fr-Mo`); times and lists of times
 * (`08:00-12:00,13:30-18:00`), times past midnight (`18:00-02:00`, `22:00-26:00`); `off` and `closed`; a weekday
 * rule without times (open all day); months and dates in front of a rule (`Apr-Sep 10:00-18:00`, `Nov-Feb`,
 * `Dec 25 off`, `Dec 24-26`, `Dec 24-Jan 02`, `Jan 01,Dec 25 off`, with or without a colon after them). Public
 * and school holidays (`PH`, `SH`) can't be known offline: those parts are skipped, as if today were not a holiday.
 *
 * Anything else (years, week numbers, `easter`, "sunrise", open ends with `+`, comments, `||` fallbacks) gives
 * null: MapsCtrl can't tell, and says so instead of guessing.
 */
object OpeningHours {
    private val DAYS = listOf("Mo", "Tu", "We", "Th", "Fr", "Sa", "Su")
    private val TIME = Regex("""^(\d{1,2}):(\d{2})-(\d{1,2}):(\d{2})$""")
    private val ADDITIONAL = Regex("""(?<=\d|off|closed),\s*(?=(?:Mo|Tu|We|Th|Fr|Sa|Su|PH|SH)\b)""")

    private val MONTHS = listOf("Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec")
    private const val MONTH = "(?:Jan|Feb|Mar|Apr|May|Jun|Jul|Aug|Sep|Oct|Nov|Dec)"
    /** A day is never the hour of a time: "Jan 10:00-12:00" is all of January, from ten. */
    private const val DAY = "(?: \\d{1,2}(?!:\\d|\\d))"
    private const val DATE_SPAN = "$MONTH$DAY?(?:-(?:$MONTH$DAY?|\\d{1,2}(?!:\\d|\\d)))?"
    /** The months and dates in front of a rule, and what follows them. */
    private val DATES = Regex("""^($DATE_SPAN(?:,\s*$DATE_SPAN)*)(?::|\s|$)\s*(.*)$""")
    private val DATE_PARTS = Regex("""^($MONTH)(?: (\d{1,2}))?(?:-(?:($MONTH)(?: (\d{1,2}))?|(\d{1,2})))?$""")

    /** [dates]: spans of days of the year as month * 100 + day, first to last; a span may run over New Year. */
    private class Rule(val days: Set<Int>?, val spans: List<IntRange>?, val additive: Boolean, val holidayOnly: Boolean, val dates: List<Pair<Int, Int>>? = null) {
        fun onDate(date: LocalDate): Boolean {
            val all = dates ?: return true
            val d = date.monthValue * 100 + date.dayOfMonth
            return all.any { (from, to) -> if (from <= to) d in from..to else d >= from || d <= to }
        }
    }

    /** True when open at [at], false when closed, null when the hours can't be read. */
    fun isOpen(spec: String?, at: LocalDateTime): Boolean? {
        val text = spec?.trim()?.takeIf { it.isNotEmpty() } ?: return null
        if (text == "24/7") return true
        if ("||" in text || '"' in text) return null
        val rules = ArrayList<Rule>()
        for (part in text.split(';')) {
            val trimmed = part.trim()
            if (trimmed.isEmpty()) continue
            ADDITIONAL.split(trimmed).forEachIndexed { i, r -> rules += parse(r.trim(), additive = i > 0) ?: return null }
        }
        if (rules.isEmpty()) return null
        val minute = at.hour * 60 + at.minute
        val today = at.toLocalDate()
        if (spansFor(rules, today).any { minute in it }) return true
        // Yesterday's times that run past midnight.
        if (spansFor(rules, today.minusDays(1)).any { it.last >= 1440 && minute + 1440 in it }) return true
        return false
    }

    private fun DayOfWeek.ordinal(): Int = value - 1

    /** The open times of [date]: the last plain rule for that day, plus any extra rules after it. */
    private fun spansFor(rules: List<Rule>, date: LocalDate): List<IntRange> {
        val day = date.dayOfWeek.ordinal()
        var out: List<IntRange> = emptyList()
        for (r in rules) {
            if (r.holidayOnly || !r.onDate(date)) continue
            if (r.days != null && day !in r.days) continue
            val spans = r.spans ?: listOf(0 until 1440)
            out = if (r.additive) out + spans else spans
        }
        return out
    }

    private fun parse(text: String, additive: Boolean): Rule? {
        var rule = text
        var dates: List<Pair<Int, Int>>? = null
        DATES.matchEntire(text)?.let { m ->
            dates = m.groupValues[1].split(',').map { dateSpan(it.trim()) ?: return null }
            // Months or dates alone ("Dec 25"): open all of those days.
            rule = m.groupValues[2].trim().ifEmpty { return Rule(null, null, additive, false, dates) }
        }
        val tokens = rule.replace(Regex(",\\s+(?=\\d)"), ",").split(Regex("\\s+")).filter { it.isNotEmpty() }
        if (tokens.isEmpty()) return null
        var i = 0
        var days: Set<Int>? = null
        var holidayOnly = false
        if (looksLikeDays(tokens[0])) {
            val parsed = days(tokens[0]) ?: return null
            days = parsed.first
            holidayOnly = parsed.first.isEmpty() && parsed.second
            i = 1
        }
        val rest = tokens.drop(i)
        val spans: List<IntRange>? = when {
            rest.isEmpty() -> if (days == null) return null else null
            rest.size == 1 && rest[0] in setOf("off", "closed") -> emptyList()
            rest.size == 1 && rest[0] == "open" -> null
            rest.size == 1 -> times(rest[0]) ?: return null
            else -> return null
        }
        return Rule(days, spans, additive, holidayOnly, dates)
    }

    /** "Apr-Sep", "Dec 25", "Dec 24-26" or "Dec 24-Jan 02" as first and last day of the year (month * 100 + day). */
    private fun dateSpan(t: String): Pair<Int, Int>? {
        val m = DATE_PARTS.matchEntire(t) ?: return null
        val (m1, d1, m2, d2, dOnly) = m.destructured
        val month1 = MONTHS.indexOf(m1) + 1
        fun day(s: String) = s.toInt().takeIf { it in 1..31 }
        return when {
            // "Dec 24-26"
            dOnly.isNotEmpty() -> {
                if (d1.isEmpty()) return null
                val a = day(d1) ?: return null
                val b = day(dOnly) ?: return null
                if (b < a) return null
                month1 * 100 + a to month1 * 100 + b
            }
            m2.isNotEmpty() -> {
                val month2 = MONTHS.indexOf(m2) + 1
                // "Apr-Sep" is whole months; "Dec 24-Jan 02" needs a day on both sides.
                if (d1.isEmpty() != d2.isEmpty()) return null
                val a = if (d1.isEmpty()) 1 else day(d1) ?: return null
                val b = if (d2.isEmpty()) 31 else day(d2) ?: return null
                month1 * 100 + a to month2 * 100 + b
            }
            d1.isNotEmpty() -> (day(d1) ?: return null).let { month1 * 100 + it to month1 * 100 + it }
            else -> month1 * 100 + 1 to month1 * 100 + 31
        }
    }

    private fun looksLikeDays(t: String): Boolean = t.split(',', '-').all { it in DAYS || it == "PH" || it == "SH" }

    /** The weekdays in "Mo-Fr,Su,PH" (0 = Monday), and whether a holiday was named. */
    private fun days(t: String): Pair<Set<Int>, Boolean>? {
        val out = HashSet<Int>()
        var holiday = false
        for (item in t.split(',')) {
            if (item == "PH" || item == "SH") { holiday = true; continue }
            val ends = item.split('-')
            when (ends.size) {
                1 -> out += DAYS.indexOf(ends[0]).takeIf { it >= 0 } ?: return null
                2 -> {
                    val a = DAYS.indexOf(ends[0]).takeIf { it >= 0 } ?: return null
                    val b = DAYS.indexOf(ends[1]).takeIf { it >= 0 } ?: return null
                    var d = a
                    while (true) { out += d; if (d == b) break; d = (d + 1) % 7 }
                }
                else -> return null
            }
        }
        return out to holiday
    }

    /** "08:00-12:00,13:00-17:30" as minute ranges from the day's midnight; an end at or before the start runs past midnight. */
    private fun times(t: String): List<IntRange>? = t.split(',').map { span ->
        val m = TIME.matchEntire(span) ?: return null
        val (h1, m1, h2, m2) = m.destructured
        val start = h1.toInt() * 60 + m1.toInt()
        var end = h2.toInt() * 60 + m2.toInt()
        if (start >= 1440 || m1.toInt() > 59 || m2.toInt() > 59 || end > 48 * 60) return null
        if (end <= start) end += 1440
        start until end
    }
}
