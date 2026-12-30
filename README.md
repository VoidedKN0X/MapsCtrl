# MapsCtrl

**Private, offline maps and navigation: your maps on your phone, nothing else.**

[![Latest release](https://img.shields.io/github/v/release/VoidedKN0X/MapsCtrl?label=download)](https://github.com/VoidedKN0X/MapsCtrl/releases/latest) ![Android 15+](https://img.shields.io/badge/Android-15%2B-3DDC84?logo=android&logoColor=white) [![License: GPL-3.0](https://img.shields.io/badge/license-GPL--3.0-blue)](LICENSE) ![Telemetry-free](https://img.shields.io/badge/telemetry-none-brightgreen) ![Offline](https://img.shields.io/badge/works-offline-brightgreen) [![Sponsor](https://img.shields.io/badge/sponsor-GitHub-ea4aaa?logo=githubsponsors&logoColor=white)](https://github.com/sponsors/VoidedKN0X)

MapsCtrl shows OpenStreetMap maps you download once, then works without a connection:
- search places, addresses and coordinates on the phone
- routes by car, moped, bike and on foot, worked out on the phone
- turn-by-turn navigation with spoken directions that name the streets, speed limits and speed camera warnings

No account, no tracking, no map tiles streamed from a server. It only goes online when you start a download, or when you ask for a public transport route.

Part of the [Ctrl series](#the-ctrl-series) by VKNXWorks.

<a href="https://apps.obtainium.imranr.dev/redirect?r=obtainium://add/https://github.com/VoidedKN0X/MapsCtrl"><img src=".github/assets/badge_obtainium.png" alt="Get it on Obtainium" height="80"></a>

## Screenshots

<p>
<img src=".github/assets/screenshots/1-map.png" width="200" alt="Map">
<img src=".github/assets/screenshots/2-route.png" width="200" alt="Route">
<img src=".github/assets/screenshots/3-place.png" width="200" alt="Place">
<img src=".github/assets/screenshots/4-search.png" width="200" alt="Search">
</p>

## Features

- **Offline vector maps** of any country or region from [download.mapsforge.org](https://download.mapsforge.org), drawn on the phone in MapsCtrl's own style: neutral greys, muted water and green, and violet only for your route, the selected place and your position. Day and night colours follow your phone's dark theme
- **Downloads:** browse continents, countries and regions, download with progress, check for updates, update and delete, see how much space maps and routing data take, or import a Mapsforge `.map` file you already have
- **Offline search** by name, address, category and coordinates (decimal, degrees-minutes-seconds or `geo:` links), with quick buttons for food, fuel, charging, parking, groceries, hotels, pharmacies, cash, toilets and transport
- **Open now:** a filter on the search screen that keeps only places open right now by their OpenStreetMap opening hours, read offline. Results and the place sheet say "Open now" or "Closed now" where the hours can be read: weekdays, times, months and dates ("Apr-Sep", "Dec 25 off"). Public and school holidays can't be known offline and count as ordinary days; hours MapsCtrl can't read (week numbers, Easter, sunrise) are left out by the filter
- **Home and Work, and recent searches:** set a place as Home or Work from its sheet for a one-tap route from the search screen; the places you pick in search are listed under Recent (stored encrypted with your saved places; clear them, or switch this off, in Settings)
- **Place sheet** with the category, address, opening hours, phone, website and other OpenStreetMap details, and **Route to**, **Save** and **Share**
- **Routes by car, moped, bike and on foot** with [BRouter](https://github.com/abrensch/brouter), from your position, a place or coordinates you type, or a point you tap on the map. Routing data is downloaded per area, only after MapsCtrl has shown you the size and you agreed
- **Moped routes** for a Belgian class A moped (25 km/h): cycle paths where there are any (wegcode art. 9.1.2), never motorways or motor roads (art. 21.1 and 22.1), and no roads or paths closed to mopeds. It is MapsCtrl's own routing profile (`moped.brf`) and can only go by the OpenStreetMap data, so check it against the local rules and the road signs
- **Route options:** avoid toll roads, motorways, unpaved roads and ferries, as far as the travel mode's routing profile allows (car: tolls, motorways, unpaved; moped: unpaved, ferries; bike and foot: ferries)
- **Stops on the way:** up to five, from search, a point on the map or coordinates; put them in order and remove them again. Navigation says when you reach one and reroutes through the ones still ahead
- **Other routes:** ask for up to two other routes, compare their time and distance, and pick one. They're drawn in grey next to the chosen one
- **Turn-by-turn navigation:** next-turn card, arrival time, time and distance left, your speed, the **speed limit** of the road, **speed camera warnings**, **spoken directions** with your phone's text-to-speech (offline voices work) and **rerouting** when you leave the route. The map turns with your direction of travel
- **Street names in directions:** "Turn left onto Rue Grimaldi", "Take the 2nd exit onto Avenue de la Costa", on the next-turn card and in the voice. The names come from the maps on your phone, so this works offline too
- **Public transport** with [Transitous](https://transitous.org) (online, only when you pick **Transit**): leave now, depart at or arrive by a time, journeys with walks, lines in their own colours, platforms, changes and delays, and the journey drawn on the map
- **Hillshading:** shaded hills and mountains, on or off under **Map layers**. The elevation data is downloaded per map in **Downloads**, after MapsCtrl has shown you its size, and can be deleted again
- **Saved places and tracks**, **track recording** (also with the screen off) and **GPX import and export** (heights included)
- **Elevation profiles:** the climb, descent and profile of every route (from the routing data) and of tracks whose GPX file has heights
- **Follow a GPX track:** follow an imported or recorded track like a route, with the distance and time left, the distance ridden, moving time, average and top speed, how far along you are and the climb still ahead. No turn directions or rerouting; leaving the track is said once
- **Over-speed alert** (off by default): a beep and a spoken warning while navigating when you go faster than the road's limit plus a margin you choose. On a moped the limit is never more than 25 km/h
- **Share your ETA with ntfy** (off by default): while navigating, your arrival time and the distance left go to an ntfy topic on a server you choose. Never your position
- **App lock** (off by default): an app PIN of 6 to 12 digits, optionally with your fingerprint, and a choice of when it locks again. It covers MapsCtrl's screens (saved places, Home and Work, tracks, recent searches); navigation, spoken directions, track recording and ETA sharing keep running while it's locked. **Forgot PIN?** asks for your phone's own screen lock first, then deletes your saved places, tracks and recent searches and resets the settings (downloaded maps stay). Also **Hide in screenshots** and **Hide in recent apps** (both off by default)
- **Downloads keep going in the background:** while a map, search, routing or terrain download runs, a "Downloading maps" notification keeps it going when you leave the app or the screen turns off
- **Back up and restore settings** to a JSON file you pick: settings only, without your ntfy topic, the app lock or where the map was last; restoring shows what will change and asks first, and can only make privacy and the lock stricter (it never turns ETA sharing on, a different ntfy server turns sharing off, and the hide switches and lock timeout only get stricter)
- **Opens `geo:` links** from other apps, at the zoom the link asks for
- **Tap the tab you're on** to go back to the top of its page; on the Map tab, back to your position
- **English, Dutch, French and German:** MapsCtrl follows your phone's language (Dutch in informal "je", for Belgium and the Netherlands; French in "vous"; German in "du"); other languages get English. Spoken directions use the same language when your phone's text-to-speech has a voice for it
- **Ctrl Tonal look:** dark and light, following your phone, one accent colour per app (or your wallpaper's), your phone's own fonts (none bundled)
- **Short vibrations** when you switch tabs, flip a switch or type your PIN; a firmer one after a wrong PIN. They are Android's own touch feedback, which has its setting in Android

**Not yet:** Android Auto, contour lines and live traffic.

## Requirements

- Android 15 or newer, on a 64-bit ARM phone (nearly every phone from the last several years)
- Works on any Android ROM as a normal app: stock Android, LineageOS, GrapheneOS, CalyxOS, /e/OS and the phone makers' own systems. It doesn't need root
- **Google-free and de-Googled:** no Google Play services, Firebase or Google location library. Your position comes from Android's own location service
- Spoken directions use your phone's text-to-speech engine. Download an offline voice in Android's text-to-speech settings to hear directions without a connection

## Install

1. Open the [latest release](https://github.com/VoidedKN0X/MapsCtrl/releases/latest) on your phone, scroll down to **Assets** and tap the file that ends in `.apk` (for example `MapsCtrl-v0.3.0.apk`). The "Source code" zip and tar.gz files are not the app; you don't need them.
2. Open it on your phone. Android may ask you to allow installing apps from your browser or file manager.
3. Open MapsCtrl, tap **Download maps** and pick your country or region.
4. Updates install over the old version. Your maps, saved places and settings are kept.

**Updating from 0.2.0:** MapsCtrl 0.3.0 is a new app with a new map format, so download your maps again (see the [changelog](CHANGELOG.md)).

**Automatic updates:** on your phone, tap the Obtainium button above. Install [Obtainium](https://github.com/ImranR98/Obtainium) first; the button adds MapsCtrl and installs every new release for you. If the button doesn't open the app, add `https://github.com/VoidedKN0X/MapsCtrl` in Obtainium by hand. If you use an F-Droid client with the CtrlF-Droid repository, MapsCtrl updates from there as well.

## Is it safe to install?

- **Open source.** All of MapsCtrl's code is in this repo, under the GPL-3.0 licence. Anyone can read it.
- **Built by GitHub, not on a personal computer.** Every release on the Releases page is built by [the build workflow](.github/workflows/build.yml) on GitHub Actions, straight from the code in this repo. Each build also checks that the app has no Google libraries and no permissions it shouldn't have. The signing key is kept away from the build: one job builds the APK without any secrets, and a separate job that runs no code from this repo signs it and checks the signature against the fingerprint below.
- **Always signed with the same key.** Android refuses to install an update signed with a different key over MapsCtrl. The SHA-256 fingerprint of MapsCtrl's signing certificate is:

  ```
  68:77:8C:2C:AF:00:30:9D:95:74:4D:2D:70:F0:7C:EF:2A:9F:D8:5F:F1:0D:B0:D5:B4:78:0E:AB:25:A1:B6:92
  ```

  Advanced users can check it with [AppVerifier](https://github.com/soupslurpr/AppVerifier).

**Check a download.** Every release is built and published by GitHub Actions, never on a personal computer:

- The release notes end with the APK's **SHA-256** checksum. Compare it with `sha256sum MapsCtrl-vX.Y.Z.apk` (or `Get-FileHash` on Windows).
- Each release APK has a signed **build provenance attestation**. With the [GitHub CLI](https://cli.github.com/), `gh attestation verify MapsCtrl-vX.Y.Z.apk -R VoidedKN0X/MapsCtrl` proves it was built by this repo's workflow from the tagged commit.
- The signing-certificate fingerprint above stays the same for every release.

**Permissions.**

| Permission | What MapsCtrl uses it for |
| --- | --- |
| Internet | Only for downloads you start (maps, search data, routing data, terrain data), public transport routes you ask for (Transitous) and, if you turn it on, ETA sharing to your ntfy server. Search, car/bike/foot routing and navigation work offline. |
| Location (*you allow it*) | Your position on the map, navigation and track recording. It stays on the phone. MapsCtrl never asks for background location. |
| Foreground service (location) | Keeps navigation and track recording going with the screen off, with a notification while it runs. |
| Foreground service (data sync) | Keeps a map, search, routing or terrain download you started going when you leave the app, with a "Downloading maps" notification while it runs. |
| Biometrics | Unlocking the app lock with your fingerprint, if you turn that on. |
| Hide other apps' overlays | Keeps other apps' floating windows off the lock and PIN screens. |
| App-internal broadcasts (`com.vknxworks.mapsctrl.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`) | Added by AndroidX so that only MapsCtrl itself can send to its own internal receivers. |

See [Privacy](#privacy) for what happens to your data.

## Getting started

- **Maps:** tab **Downloads**, then **Add maps**. Turn **Search data** off if you only want to look at the map (it saves about a third of the space).
- **Search:** tap the search bar. Type a name, a street with a house number, a category such as "pharmacy", or coordinates.
- **A place:** tap a symbol or name on the map, or long-press anywhere for a pin.
- **Route:** **Route to** on a place, choose car, moped, bike or foot. Tap **From** to start somewhere else than your position, **Add a stop** for a stop on the way, **Route options** for what to avoid, and **Other routes** under the result to compare routes. The first route in an area asks to download routing data.
- **Public transport:** in route planning, pick **Transit**. **Change** sets a departure or arrival time; tap a journey to see its walks, lines, platforms and stops.
- **Navigate:** **Start**. Tap the speaker to mute, **End** to stop.
- **Hillshading:** the layers button on the map. Download terrain data for your maps under **Downloads > Terrain data**.
- **Follow a track:** tab **Saved**, tap a track, pick how you travel and **Follow**. The same sheet shows its elevation profile.
- **Settings** (profile picture, top right): units, map colours, voice, speed limit and camera warnings, over-speed alert, public transport, ETA sharing, and under **Privacy** the app lock, Hide in screenshots, Hide in recent apps and recent searches.

## Privacy

**Telemetry-free.** MapsCtrl has no analytics, crash reporting, usage stats or tracking of any kind, and no account.

MapsCtrl connects to these servers, and only when you start it:

| Server | When | What is sent |
| --- | --- | --- |
| `download.mapsforge.org` | You open **Add maps**, download or update a map, or tap **Check for updates** | A normal HTTPS request for the list or the file. No location, no identifiers; the user agent is only `MapsCtrl/<version>` |
| `brouter.de` | A route needs routing data and you tap **Download** | The same: the list of tiles, then the tiles you agreed to |
| `elevation-tiles-prod.s3.amazonaws.com` | You tap **Download** for a map's terrain data (hillshading) | The size check and the elevation tiles you agreed to. No location beyond which 1° tiles you download |
| `api.transitous.org` | Only when you pick **Transit** in route planning, and when you change the start, destination or time while it's picked | Your start and destination points (rounded to about 1 m) and the time you chose, nothing else. The user agent names MapsCtrl, its version and this repo's URL, as Transitous asks of apps. To hide Transit completely: **Settings > Public transport** |
| Your ntfy server | Only with **Share my ETA** on, while navigating, and for **Send a test message** | Your destination's name (as the message title, in the request's address), arrival time and distance left, to the topic you set, over HTTPS |

- Search, car/bike/foot routes and navigation run on the phone. MapsCtrl never sends what you search for or where you go; the one exception is a public transport search, which you start yourself and which sends only the two points and the time to Transitous ([its privacy policy](https://transitous.org/privacy/)).
- No map tiles or geocoding from online services, and no car, bike or foot routing from them.
- Your maps, saved places, tracks and settings are stored in MapsCtrl's private storage and can't be read by other apps. Android backups don't include them.
- Your saved places and tracks are also encrypted in that storage (AES-256-GCM, with a key that's protected by the phone's secure hardware and never leaves the phone), so a copy of MapsCtrl's files taken off the phone doesn't show them. Downloaded maps, search, routing and terrain data and your settings are not encrypted. GPX exports are ordinary files: keep them somewhere safe yourself. Because the key stays on the phone, an older version of MapsCtrl can't read the encrypted file; export to GPX before going back to one.
- With the **app lock** on, MapsCtrl's screens stay covered until you enter your app PIN (or fingerprint). The PIN itself is never stored: it's checked with a slow key derivation and a key in the phone's secure hardware, and wrong PINs make you wait longer and longer. The lock covers the screens only; navigation, the navigation notification and ETA sharing go on while locked.
- The Support, Report a bug, Source code and Licence links, and websites on a place sheet, open in your browser only when you tap them.

## Security

Found a security problem? Please don't open a public issue: [report it privately](https://github.com/VoidedKN0X/MapsCtrl/security/advisories/new). [SECURITY.md](SECURITY.md) says what counts, which versions get fixes and how releases are built and protected.

## How MapsCtrl is made

MapsCtrl is a one-person project by VoidedKN0X (VKNXWorks). Much of the code is written with the help of AI (Claude, by Anthropic). I decide what the app does, review the changes and use the app myself. Every change is listed in the [changelog](CHANGELOG.md), and you can read every line of code here.

Since 0.3.0 MapsCtrl is written from scratch on its own engine; it is not based on another maps app.

## Build from source

You need [Android Studio](https://developer.android.com/studio), or JDK 17 or newer and the Android SDK.

1. Clone the repo:
   ```bash
   git clone https://github.com/VoidedKN0X/MapsCtrl.git
   cd MapsCtrl
   ```
2. Build the app:
   ```bash
   ./gradlew assembleDebug
   ```
   On Windows, use `gradlew.bat assembleDebug`.
3. The APK is in `app/build/outputs/apk/debug/`. Copy it to your phone and install it.

BRouter isn't published on Maven Central, so its routing core is built from source in the `brouter/` folder (see [brouter/README.md](brouter/README.md)). Unit tests: `./gradlew :app:testDebugUnitTest`.

**Dependency verification.** Every library and build plugin download is checked against the sha256 checksums in `gradle/verification-metadata.xml`, and the build fails on any mismatch. When you change a dependency, a plugin or the Gradle version, run the **Dependency verification metadata** workflow (Actions tab, *Run workflow*), check the diff of the file it prints and commit it in the same push.

## Support the project

MapsCtrl is free and open source. If it's useful to you, you can support development on [GitHub Sponsors](https://github.com/sponsors/VoidedKN0X). Please report bugs and ideas with the [bug report and feature request forms](https://github.com/VoidedKN0X/MapsCtrl/issues/new/choose). Starring the repo helps too.

## The Ctrl series

Native apps for self-hosted services and everyday tools, all with the same design. Most of them exist for Android and for Linux phones (postmarketOS / Phosh). The Android apps install from their Releases page or the [CtrlF-Droid](https://github.com/VoidedKN0X/CtrlF-Droid) F-Droid repo, the Linux apps with apk from the [Ctrl apk repository](https://github.com/VoidedKN0X/ctrl-apk).

| App | What it's for | Android | Linux |
| --- | --- | --- | --- |
| AdCtrl | Control your AdGuard Home DNS server | [AdCtrl](https://github.com/VoidedKN0X/AdCtrl) | [AdCtrl-Linux](https://github.com/VoidedKN0X/AdCtrl-Linux) |
| ArrCtrl | Radarr, Sonarr, Prowlarr, Bazarr, qBittorrent, autobrr and Cleanuparr in one app | [ArrCtrl](https://github.com/VoidedKN0X/ArrCtrl) | [ArrCtrl-Linux](https://github.com/VoidedKN0X/ArrCtrl-Linux) |
| AskCtrl | Chat with Claude, OpenAI and your own AI servers, with your own keys | [AskCtrl](https://github.com/VoidedKN0X/AskCtrl) | [AskCtrl-Linux](https://github.com/VoidedKN0X/AskCtrl-Linux) |
| AuthCtrl | Offline two-factor authenticator with an encrypted vault | [AuthCtrl](https://github.com/VoidedKN0X/AuthCtrl) | [AuthCtrl-Linux](https://github.com/VoidedKN0X/AuthCtrl-Linux) |
| BeamCtrl | TV remote for phones with an IR blaster | [BeamCtrl](https://github.com/VoidedKN0X/BeamCtrl) | – |
| BinCtrl | Waste collection calendar for Belgium, with reminders | [BinCtrl](https://github.com/VoidedKN0X/BinCtrl) | [BinCtrl-Linux](https://github.com/VoidedKN0X/BinCtrl-Linux) |
| CallCtrl | Phone app: dialer, call history and in-call screen | [CallCtrl](https://github.com/VoidedKN0X/CallCtrl) | – |
| CameraCtrl | Private camera with RAW (DNG) on every lens | [CameraCtrl](https://github.com/VoidedKN0X/CameraCtrl) | [CameraCtrl-Linux](https://github.com/VoidedKN0X/CameraCtrl-Linux) |
| ChatCtrl | Matrix chat client for matrix.org and self-hosted Synapse | [ChatCtrl](https://github.com/VoidedKN0X/ChatCtrl) | [ChatCtrl-Linux](https://github.com/VoidedKN0X/ChatCtrl-Linux) |
| ClockCtrl | Alarms, timers, stopwatch and world clock | [ClockCtrl](https://github.com/VoidedKN0X/ClockCtrl) | [ClockCtrl-Linux](https://github.com/VoidedKN0X/ClockCtrl-Linux) |
| ContactCtrl | Contacts: browse, edit, import and export | [ContactCtrl](https://github.com/VoidedKN0X/ContactCtrl) | – |
| CordCtrl | Unofficial, native Discord client | [CordCtrl](https://github.com/VoidedKN0X/CordCtrl) | [CordCtrl-Linux](https://github.com/VoidedKN0X/CordCtrl-Linux) |
| CraftyCtrl | Manage Minecraft servers on Crafty Controller | [CraftyCtrl](https://github.com/VoidedKN0X/CraftyCtrl) | [CraftyCtrl-Linux](https://github.com/VoidedKN0X/CraftyCtrl-Linux) |
| DateCtrl | Calendar for the calendars on your phone and your accounts | [DateCtrl](https://github.com/VoidedKN0X/DateCtrl) | [DateCtrl-Linux](https://github.com/VoidedKN0X/DateCtrl-Linux) |
| DiagCtrl | Offline phone tests and reports | [DiagCtrl](https://github.com/VoidedKN0X/DiagCtrl) | – |
| DocCtrl | Private, offline viewer for PDFs, e-books and comics | [DocCtrl](https://github.com/VoidedKN0X/DocCtrl) | [DocCtrl-Linux](https://github.com/VoidedKN0X/DocCtrl-Linux) |
| FilesCtrl | File manager with NFS, SMB, SFTP, FTP and WebDAV | [FilesCtrl](https://github.com/VoidedKN0X/FilesCtrl) | [FilesCtrl-Linux](https://github.com/VoidedKN0X/FilesCtrl-Linux) |
| FluxCtrl | Native Fluxer chat client with voice and video calls | [FluxCtrl](https://github.com/VoidedKN0X/FluxCtrl) | [FluxCtrl-Linux](https://github.com/VoidedKN0X/FluxCtrl-Linux) |
| FrigateCtrl | Watch and review your Frigate NVR cameras | [FrigateCtrl](https://github.com/VoidedKN0X/FrigateCtrl) | [FrigateCtrl-Linux](https://github.com/VoidedKN0X/FrigateCtrl-Linux) |
| GalleryCtrl | Private, offline gallery with an encrypted vault | [GalleryCtrl](https://github.com/VoidedKN0X/GalleryCtrl) | [GalleryCtrl-Linux](https://github.com/VoidedKN0X/GalleryCtrl-Linux) |
| HomeCtrl | Native app for your Home Assistant | [HomeCtrl](https://github.com/VoidedKN0X/HomeCtrl) | [HomeCtrl-Linux](https://github.com/VoidedKN0X/HomeCtrl-Linux) |
| ImmichCtrl | Photos and backup for your Immich server | [ImmichCtrl](https://github.com/VoidedKN0X/ImmichCtrl) | [ImmichCtrl-Linux](https://github.com/VoidedKN0X/ImmichCtrl-Linux) |
| JellyCtrl | Movies, shows, music and Live TV from Jellyfin | [JellyCtrl](https://github.com/VoidedKN0X/JellyCtrl) | [JellyCtrl-Linux](https://github.com/VoidedKN0X/JellyCtrl-Linux) |
| LijnCtrl | Live De Lijn bus and tram departures | [LijnCtrl](https://github.com/VoidedKN0X/LijnCtrl) | [LijnCtrl-Linux](https://github.com/VoidedKN0X/LijnCtrl-Linux) |
| LinkCtrl | Connect your phone and computer (KDE Connect) | [LinkCtrl](https://github.com/VoidedKN0X/LinkCtrl) | [LinkCtrl-Linux](https://github.com/VoidedKN0X/LinkCtrl-Linux) |
| LumenCtrl | Private, offline photo and video editor | [LumenCtrl](https://github.com/VoidedKN0X/LumenCtrl) | [LumenCtrl-Linux](https://github.com/VoidedKN0X/LumenCtrl-Linux) |
| MailCtrl | Email for Gmail and Proton Mail | [MailCtrl](https://github.com/VoidedKN0X/MailCtrl) | [MailCtrl-Linux](https://github.com/VoidedKN0X/MailCtrl-Linux) |
| **MapsCtrl** (this app) | Private, offline maps and navigation | [MapsCtrl](https://github.com/VoidedKN0X/MapsCtrl) | [MapsCtrl-Linux](https://github.com/VoidedKN0X/MapsCtrl-Linux) |
| MemoCtrl | Notes on your Memos server | [MemoCtrl](https://github.com/VoidedKN0X/MemoCtrl) | [MemoCtrl-Linux](https://github.com/VoidedKN0X/MemoCtrl-Linux) |
| NaviCtrl | Music player for Navidrome servers | [NaviCtrl](https://github.com/VoidedKN0X/NaviCtrl) | [NaviCtrl-Linux](https://github.com/VoidedKN0X/NaviCtrl-Linux) |
| NtfyCtrl | Shared ntfy push service for the Ctrl apps, with topics and history | – | [NtfyCtrl-Linux](https://github.com/VoidedKN0X/NtfyCtrl-Linux) |
| PaperCtrl | Scan and browse documents on Paperless-ngx | [PaperCtrl](https://github.com/VoidedKN0X/PaperCtrl) | [PaperCtrl-Linux](https://github.com/VoidedKN0X/PaperCtrl-Linux) |
| PrintCtrl | Bambu Lab printers through Bambuddy, and Spoolman spools | [PrintCtrl](https://github.com/VoidedKN0X/PrintCtrl) | [PrintCtrl-Linux](https://github.com/VoidedKN0X/PrintCtrl-Linux) |
| ProxCtrl | Manage your Proxmox VE server | [ProxCtrl](https://github.com/VoidedKN0X/ProxCtrl) | [ProxCtrl-Linux](https://github.com/VoidedKN0X/ProxCtrl-Linux) |
| RecorderCtrl | Private, offline voice recorder | [RecorderCtrl](https://github.com/VoidedKN0X/RecorderCtrl) | [RecorderCtrl-Linux](https://github.com/VoidedKN0X/RecorderCtrl-Linux) |
| ReelCtrl | Video and music player for the files on your phone and network streams | [ReelCtrl](https://github.com/VoidedKN0X/ReelCtrl) | [ReelCtrl-Linux](https://github.com/VoidedKN0X/ReelCtrl-Linux) |
| RideCtrl | Offline maintenance, fuel and mod log for your vehicles | [RideCtrl](https://github.com/VoidedKN0X/RideCtrl) | [RideCtrl-Linux](https://github.com/VoidedKN0X/RideCtrl-Linux) |
| SeerrCtrl | Request movies and shows on Seerr / Jellyseerr | [SeerrCtrl](https://github.com/VoidedKN0X/SeerrCtrl) | [SeerrCtrl-Linux](https://github.com/VoidedKN0X/SeerrCtrl-Linux) |
| SendCtrl | Send files and text to nearby devices with LocalSend | [SendCtrl](https://github.com/VoidedKN0X/SendCtrl) | [SendCtrl-Linux](https://github.com/VoidedKN0X/SendCtrl-Linux) |
| ShutterCtrl | Remote control and photo transfer for Canon cameras | [ShutterCtrl](https://github.com/VoidedKN0X/ShutterCtrl) | – |
| SkyCtrl | Weather, air quality, pollen and warnings for your places | [SkyCtrl](https://github.com/VoidedKN0X/SkyCtrl) | [SkyCtrl-Linux](https://github.com/VoidedKN0X/SkyCtrl-Linux) |
| SoundCtrl | JBL headphones and speakers, without the account | [SoundCtrl](https://github.com/VoidedKN0X/SoundCtrl) | – |
| SumCtrl | Offline calculator, unit converter and work tools | [SumCtrl](https://github.com/VoidedKN0X/SumCtrl) | [SumCtrl-Linux](https://github.com/VoidedKN0X/SumCtrl-Linux) |
| SynapseCtrl | Administer your Matrix Synapse server | [SynapseCtrl](https://github.com/VoidedKN0X/SynapseCtrl) | [SynapseCtrl-Linux](https://github.com/VoidedKN0X/SynapseCtrl-Linux) |
| TalkCtrl | Cardo intercom settings, radio and updates | [TalkCtrl](https://github.com/VoidedKN0X/TalkCtrl) | – |
| TapoCtrl | Tapo plugs, bulbs and cameras on your home network | [TapoCtrl](https://github.com/VoidedKN0X/TapoCtrl) | [TapoCtrl-Linux](https://github.com/VoidedKN0X/TapoCtrl-Linux) |
| TextCtrl | Private SMS and MMS messaging | [TextCtrl](https://github.com/VoidedKN0X/TextCtrl) | – |
| TrueCtrl | Monitor and manage your TrueNAS server | [TrueCtrl](https://github.com/VoidedKN0X/TrueCtrl) | [TrueCtrl-Linux](https://github.com/VoidedKN0X/TrueCtrl-Linux) |
| TubeCtrl | YouTube without ads, with SponsorBlock, Return YouTube Dislike and DeArrow | [TubeCtrl](https://github.com/VoidedKN0X/TubeCtrl) | [TubeCtrl-Linux](https://github.com/VoidedKN0X/TubeCtrl-Linux) |
| VaultCtrl | Bitwarden and Vaultwarden password manager | [VaultCtrl](https://github.com/VoidedKN0X/VaultCtrl) | [VaultCtrl-Linux](https://github.com/VoidedKN0X/VaultCtrl-Linux) |
| WakeCtrl | Keep the screen awake, per app or while charging | [WakeCtrl](https://github.com/VoidedKN0X/WakeCtrl) | – |
| WrtCtrl | Manage your OpenWrt router | [WrtCtrl](https://github.com/VoidedKN0X/WrtCtrl) | [WrtCtrl-Linux](https://github.com/VoidedKN0X/WrtCtrl-Linux) |

## License and credits

MapsCtrl is licensed under the [GNU General Public License v3.0](LICENSE). © VKNXWorks

- **Map data:** © [OpenStreetMap](https://www.openstreetmap.org/copyright) contributors, available under the Open Database License (ODbL). Maps and search data are the Mapsforge files from download.mapsforge.org; routing data is BRouter's from brouter.de; both are made from OpenStreetMap.
- **Terrain data** for hillshading: [Terrain Tiles](https://registry.opendata.aws/terrain-tiles/) by Mapzen / Tilezen on AWS Open Data (the "skadi" `.hgt` tiles), made from SRTM, GMTED2010 and 3DEP (courtesy of the U.S. Geological Survey), ETOPO1 (NOAA), EU-DEM (produced using Copernicus data and information funded by the European Union) and national sources including © Kartverket, © Commonwealth of Australia (Geoscience Australia) 2017, LINZ, Canada's CDEM (Open Government Licence – Canada), INEGI and the UK Environment Agency. The sources are public domain or open licences that allow redistribution with attribution; the full list and wording are in [Tilezen's attribution document](https://github.com/tilezen/joerd/blob/master/docs/attribution.md).
- **Public transport** journeys: [Transitous](https://transitous.org), a free, community-run [MOTIS](https://github.com/motis-project/motis) service, from timetables published by transport operators ([sources and their licences](https://transitous.org/sources/)). MapsCtrl links to the sources from every transit result.
- **[Mapsforge](https://github.com/mapsforge/mapsforge)** draws the maps: LGPL-3.0, used unchanged from Maven Central. MapsCtrl's map style (`CtrlRenderTheme`) and symbols are its own.
- **[BRouter](https://github.com/abrensch/brouter)** works out routes: MIT licence. Its routing core and the car, bike and foot profiles are included unchanged; the moped profile (`moped.brf`) is MapsCtrl's own, built on the car profile's structure in `brouter/` and `app/src/main/assets/brouter/` (see [brouter/LICENSE](brouter/LICENSE)).
- **[AndroidSVG](https://github.com/BigBadaboom/androidsvg)** (Apache 2.0) draws the map symbols. **SQLite** (public domain), bundled through AndroidX's sqlite-bundled, reads the search data (Android's own SQLite lacks the R-tree and full-text modules it needs). AndroidX, Jetpack Compose, Material 3 and Kotlin libraries are Apache 2.0.
- **Fonts**: none bundled; the app uses your phone's own fonts.
