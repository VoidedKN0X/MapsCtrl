# Changelog

What changed in each MapsCtrl release. Every release on the [Releases page](https://github.com/VoidedKN0X/MapsCtrl/releases) also lists the exact changes in that build.

To publish a new version: bump `versionCode` and `versionName` in `app/build.gradle.kts`, add a section here, and push to `main`. Pushes without a version bump only build; they don't make a release.

## v0.17.8 (2027-01-01)

Checked before this release was published, without map servers, with builds that can't use the network and are shrunk like the released one, and without a crash. **On a Samsung Galaxy S9:** updated from 0.17.7 with the app lock on, where a wrong PIN was refused and the right one opened the app. Also there: the list "Travel mode", in six text sizes on its side and in three upright: opened, an entry tapped, scrolled to its last line and closed with Back. Not tried: real map servers and a real fingerprint.

### Fixed
- **A panel that fills almost the whole screen reacts to taps.** In two of the Ctrl apps, such a panel took no tap and didn't close with Back, with the phone on its side or with large text. MapsCtrl has the same kind of panel; a narrow strip above it stays free now.

## v0.17.7 (2026-12-31)

Checked before this release was published, with made-up places, with copies shrunk like the released one that can't use the network (one could only reach a made-up server on a computer), and without a crash of MapsCtrl. **On a Samsung Galaxy S9:** updated from 0.17.6 with places from a GPX file and a PIN: the places were kept, a wrong PIN was refused and the right one opened MapsCtrl; a place with a long name renamed; coordinates typed as the start of a route with the phone on its side, and found; two things to avoid named in words; the app lock turned off and on again, each with a restart. **On an Android emulator:** every field, each with the keyboard open: searching, the start of a route, coordinates, the name of a place and of a track, and the server and topic for sharing your arrival, in English upright and on its side, and in German with the largest text on its side: the text typed was in sight. The route page in four languages with the normal and the largest text, with three things to avoid; coordinates as a start, upright and on its side. Eleven settings changed and still there after a restart, and the test message reached the made-up server; the settings, the places and a track saved to files and read into an emptied MapsCtrl. **Not tried:** finding a place by its name with a downloaded map, a real route, your location, and a real finger.

### Fixed
- **The route page says what is avoided in proper words:** "Avoiding toll roads, motorways" instead of "Avoiding Avoid toll roads, Avoid motorways". With several choices or large text the line wraps instead of ending in dots.
- **The name of a saved place or track can be 100 characters long.** Before, a name stopped at 40, and a longer one from an imported file lost its end as soon as you changed a letter.
- **With the phone on its side there is more room for what you type** when you rename a place or type coordinates: the question's title makes way, so that with the largest text the field isn't half behind the keyboard any more. The buttons follow the text and are reached by scrolling.
- While you search for a start or a stop, what is found stands right under the field, above the keyboard. With the phone on its side there is no room for it: press the Search key, which closes the keyboard, and it is there.
- In French, the words before the start and the end of a route fit on one line, and the moped's name no longer ends in dots.
- With the phone on its side, the server and topic for sharing your arrival time in Settings are in sight while you type. They were behind the keyboard.
- Coordinates with decimal commas can also have a comma and a space between them, such as 50,85, 4,35.

### Changed
- The keyboard no longer corrects server addresses, topics and coordinates.

## v0.17.6 (2026-12-31)

Checked before this release was published, with made-up places and a made-up track, with test copies that can't use the network, and without a crash of MapsCtrl. **On a Samsung Galaxy S9,** with copies shrunk like the released one: places and a track were imported from a GPX file in 0.17.5, with a PIN on; after the update the PIN opened MapsCtrl, and the places and the track were still there. The panel of a track was opened in English with large and the largest text: all four travel modes were whole. The app lock was turned off and on again, each with a restart. Pages were looked at with the largest text upright, and on their side with the largest and the normal text. **On an Android emulator:** the panel of a track in Dutch and German with the largest text and in French with large and the largest text, in 0.17.5 and in this version: the last travel mode and the button "Show on map" were cut before, and are whole now. With copies that measure every page: German and French with the largest text upright, German on its side with the largest and the normal text, with the lists, panels and questions open. **Not tried:** a real position, navigation, the public transport service, map downloads, and a real finger.

### Fixed
- **With large text, the choices under "Follow as" on a saved track can all be read.** The last one was only dots. They wrap to the next line now.
- The button "Show on map" of a saved track shows all of its words. With large text, the second line was cut off.
- **With the phone on its side and large text, the panels of a saved track, the map layers and the route options scroll to their end.** "Follow" and "Show on map" of a track couldn't be reached there.
- With large text, the names of the travel modes on the route page can be read whole. In French, "Transports" ended in dots.
- With large text, names and addresses of places you searched for or saved get more lines instead of ending in dots.
- With large text, "Downloads" shows in full how many maps you have and how much space is free. Both ended in dots.

## v0.17.5 (2026-12-30)

Checked before this release was published, with made-up places, with test copies shrunk like the released one that can't use the network, and without a crash of MapsCtrl. **On a Samsung Galaxy S9:** three places and a track were imported, and one place was shown on the empty map. They were exported to a new GPX file, also when Android had ended MapsCtrl while its file page was open: both files were whole, with all places and the track. The settings were saved to a new file, over an earlier, longer one, and with MapsCtrl ended in between: all three were whole, with nothing left of the earlier one. Updated from 0.17.4 with a PIN: the PIN opened MapsCtrl, the places and the track were still there, and the lock could be turned off and on again. The two questions of "Forgot PIN?" were opened in four languages, with normal and the largest text, upright and on their side: both could be read to their last word, and the buttons stood whole on the screen. **On an Android emulator:** an export of 1200 places was broken off halfway. This version said that the file couldn't be written and deleted it; 0.17.4 left half of it. With MapsCtrl ended while the file page was open, and its settings or saved places unreadable after that, no empty file was left. A GPX file was written over an earlier, longer one and nothing was left of that one; this was done in a made-up storage app, because Android's own file page didn't let an earlier .gpx file be chosen. The pages that need no map or search were opened with the largest text in German and French and measured: no name or explanation of a setting was cut any more, and no button was off the screen or covered. The place sheet, the route planner and the navigation were opened with made-up routes and positions, in German, a few times in French, upright and on their side, with normal and the largest text, also over a light map without streets and with a long street name: both warnings, the turn, your speed, "Mute" and "End" stood free and whole on the screen. "Mute" and "End" held for a second and a half worked while a new position came every second. These looks at the pages and the panels were done with test builds that weren't shrunk; the navigation, also on arrival, was opened once more with a shrunk one. With a shrunk one too, in German, upright and on its side, with normal and the largest text, and with both warnings on the screen, the navigation was used by touch: "Mute" and back, "+" and "−", moving the map, "Back to my position", and "End", which ended the trip. Your position stood free of the panels each time. The public transport planner was opened with made-up journeys in the same ways, and in French with the largest text: the travel modes were whole, the question about the time could be read whole, and a journey could be opened and read to its end (picked with test commands, not by touch). **Not tried:** a real drive, calculating a route, downloads, asking for real public transport journeys and your real location.

### Fixed
- **With the phone on its side, the panels over the map stand beside each other, in the left and the right half.** Before, they lay over each other, at normal text size too: in the planner the result covered the destination, the travel modes and the route options, during navigation the speed lay over the warnings, and an open place covered the search.
- **During navigation the warnings (too fast, speed camera) are always whole on the screen.** When room is short, a long street name gets shorter instead.
- **During navigation your position stays in sight.** It stands where the panels leave the map free, also after zooming. Before, it was always in the middle of the screen: with the largest text it lay under the panels, and on its side at their edge.
- With large text, the public transport planner shows the travel modes, the times and the names of stops whole. Before, a time could be broken over two lines and a name end in dots.
- The next turn has a dark or light background of its own, so that it can be read over any map. Before, light text could stand on a light map.
- With large text, "Start" in the planner stays on the screen, also with stops and notices; what is above it scrolls. The travel modes, the names of places, and the time, distance and arrival are no longer cut.
- **A settings file or GPX file that couldn't be written to its end is deleted.** Before, half a file could stay behind and look like a good backup.
- When your settings or saved places can't be read, MapsCtrl refuses to export them. That no longer leaves an empty file behind when Android had ended MapsCtrl in the meantime.
- With the phone on its side, or with large text, a question uses more of the screen and scrolls as a whole, so that a long one can be read to its end. Buttons that don't fit beside each other stand under each other.
- While a list is open at the bottom of the screen, the letters of the status bar follow a change between light and dark.
- The names of settings and their explanations get the lines they need. Before, a long one ended in dots, mostly with large text; the sources of the terrain data were cut at normal size as well. With large text, the title of a page may take two lines.

### Changed
- The text under the downloads no longer says that MapsCtrl only connects for a download: public transport and ETA sharing connect too, when you use them.

## v0.17.4 (2026-12-26)

Checked before this release was published, with test builds shrunk like the released ones, made-up places and a made-up ntfy server, without internet and without a crash. **On a Samsung Galaxy S9:** updating from 0.17.3 with the app lock on, where both places stayed; a wrong PIN, after which every key looked as before; turning the lock off and on again with a restart after each, also with Cancel and Back tapped while it was being saved; typing four digits, turning the phone and finishing the PIN, in Dutch and German with large text; damaged settings, where saving them to a file said so, left no file and didn't change an earlier one; "Forgot PIN?" to the end, after which a new place was saved and still there after a restart; and two test messages to ntfy with a pause between them, which arrived once each, and once when no answer came. It opened in 0.32 seconds instead of 0.40 (average of three starts). **On an Android emulator:** turning the lock off and on, the turned PIN page, the fingerprint, which now asks for the PIN first, the first page in Dutch, German and French, and the pages with large text and in the light theme. **Only in automatic tests:** a lock that can't be turned off because the app locks at that moment, and a "Forgot PIN?" that couldn't delete everything. **Not tried:** downloading or importing a map, navigation, public transport, your location, and a real fingerprint.

### Security
- "Forgot PIN?" also deletes the key that your saved places and tracks were encrypted with, and only counts when that is gone too. Before, the key stayed on the phone, with nothing left to open.

### Changed
- **Turning on fingerprint unlock asks for your PIN first.** That way nobody can add their own finger while the app happens to be open. If it is on already, nothing changes.
- A message to ntfy (sharing your ETA, or the test message) always gets a connection of its own and goes out once: when no answer comes, it isn't sent again.

### Fixed
- Turning the lock off is refused when the app locks at that same moment.
- Back and Cancel no longer leave a PIN page while your PIN is being checked or saved. The page says "Saving…" meanwhile.
- The PIN keys no longer move when a longer message comes or goes.
- With the phone on its side, the PIN keys are beside the title. Before, some or all of them were below the edge of the screen.
- The message when "Forgot PIN?" couldn't delete everything is short enough to be read whole.
- After a wrong PIN, some of the keys you had pressed lost their background.
- When your settings can't be read, saving them to a file says so and leaves no empty file behind.

## v0.17.3 (2026-12-25)

Checked before this release was published, on a Samsung Galaxy S9 with test builds shrunk like the released ones, made-up places, and stand-ins for a busy and a lost key and for the fingerprint, without internet and without a crash: exporting one track, with MapsCtrl ended while the file was being picked, where 0.17.2 wrote the saved place into the file too and this version only the track; updating from 0.17.2 with the app lock on, where the saved place stayed; turning the lock off and on again; a busy key, which was said, and the places were back once it worked; a lost key, which was said, with "Start empty" as a choice, and the old places joined the new ones when the key worked again; the way back in with a fingerprint when the PIN's key was lost; damaged settings, which 0.17.2 silently replaced by the standard ones and this version says and keeps, with "Try again" and "Start over"; a damaged lock file, where the PIN still worked; and "Forgot PIN?" to the end. **With test commands instead of taps:** saving the made-up places and damaging the keys and files. **Only in automatic tests:** a full storage, a lock that can't be turned off or reset because nothing can be saved, and both lock files damaged. **Not tried:** downloading or importing a map, navigation, public transport, ntfy, your location, a phone that really lost its keys and a real fingerprint.

### Security
- **Exporting one track never exports all your places any more.** With 0.17.2 that could happen when Android closed MapsCtrl while you picked the file: all your saved places and tracks were written to a file with the name of the one track. Now it is still the track you chose, or nothing.
- **If you shared a track with somebody,** look what is in the file: import it into MapsCtrl, or open it in a text editor. "wpt" in it stands for a saved place, and a file of one track has none. If there are places in it, delete the shared file where you can, and export the track again with this version.

### Fixed
- **Your PIN works again after a phone update that broke its key.** Some phones lose the key behind the PIN when the system is updated, and then refuse the right PIN. MapsCtrl now says so, and lets you in with your fingerprint or by resetting the lock with your phone's screen lock. What the app keeps stays.
- **Saved places and tracks after a phone update.** Some phones lose the key that encrypts them when the system is updated. The key is now kept in a way that doesn't depend on the phone's separate security chip; a key that still works moves over by itself.
- **"Start empty" keeps what can't be opened, and brings it back** by itself if the key ever works again: the old places and tracks then join the new ones. What was encrypted only with a key that is really lost can't be recovered, also not by an app update. A GPX file you exported earlier can be imported.
- **When the phone's secure storage is only busy for a moment,** the app tries again by itself. "Start empty" is only offered when the key is lost, or after trying again didn't help.
- **Places and tracks are never saved unencrypted any more.** Earlier versions did that when there was no key. The app now says that they aren't saved yet, and keeps trying.
- **A save that can't be put in its place no longer removes the copy that was there.**
- A message over ntfy is sent once. It could be sent a second time by itself when the connection broke before the answer.
- A web page that comes back instead of an answer from ntfy, such as a sign-in page, is no longer taken for "sent".
- **A damaged list of downloaded maps loses no map.** MapsCtrl keeps a second copy of the list, and otherwise makes it again from the map files on your phone.
- An imported map takes the place of the earlier one only when it is complete.
- **Settings that can't be read are no longer taken for the standard ones.** MapsCtrl says so and lets you try again or start over. Until then MapsCtrl hides itself in screenshots and recent apps, sends nothing to ntfy, leaves out public transport, remembers no searches and warns when you go too fast, and nothing is written over the damaged file.
- **A damaged lock file no longer turns the app lock off.** MapsCtrl keeps a second copy, and your PIN is checked with that. If both can't be read, the app stays locked.
- Turning the app lock off only counts once that is saved. When it can't be, the lock stays on, your PIN keeps working and MapsCtrl says so.
- **An exported GPX file never leaves out your places and tracks,** also when Android ended MapsCtrl while you were choosing where to save it. The same goes for your own settings in a settings file.

## v0.17.2 (2026-12-23)

Checked before this release was published, with test builds on a Samsung Galaxy S9: updating from 0.17.1 with the app lock on, and the setting in Dutch at normal size and at the largest text size.

### Fixed
- **Dutch, large text:** the setting for speed camera warnings no longer breaks in the middle of a word. It is now called "Waarschuwen voor flitspalen".

## v0.17.1 (2026-12-23)

Checked on a phone before this release was published: a test build of this version with a made-up place and the map of the Faroe Islands. After the update from 0.17.0 with an app lock, the saved place was still there. "Forgot PIN?", with the app stopped right after confirming, deleted the places and left the folder with downloaded maps alone (with a made-up file in it). With the compass on, 0.17.0 kept the sensor going after leaving the app; this version stops it. Hillshading was looked at on the dark and the light map. Not tried on a phone: confirming the reset with the phone's screen lock, a reset during a recording, and glaciers.

### Fixed
- **"Forgot PIN?" really deletes your saved places.** When the file with your places couldn't be opened, it stayed behind while the lock came off; now it goes, with any copy that was set aside, and the lock comes off last. A reset that was cut off is finished at the next start. MapsCtrl asks a second time before it deletes, and a track being recorded isn't saved.
- **The compass stops when you leave MapsCtrl.** The sensor went on in the background when the map was following your direction.
- **Hillshading no longer draws blocks in the sea.** The elevation data is coarse in places and holds land well outside the real coastline. The shading now keeps to the map's own coast.
- **Hills can be seen on the dark map.** Shading only ever made the map darker, which can't be seen on a map that is nearly black. On the dark map the slopes that face the light are now lit instead. Glaciers are a little lighter there too.

### Changed
- The blur behind the tab bar is the app's own code now, drawn only when what's behind it changes, instead of a library's. It looks the same.
- Rows with a switch show their icon in the same tile as the other rows.

## v0.17.0 (2026-12-22)

Checked on a phone (Galaxy S9, Android 16) with the Faroe Islands map, its search, routing and terrain data, and a simulated position: search, the place sheet, routes, navigation, hillshading, links from other apps, all four tabs, dark and light, large text, the four languages and landscape; and as an update over 0.16.2 with its maps and saved places.

### Added
- **Opening hours with months and dates.** "Open now" and the place sheet now read hours such as "Apr-Sep 10:00-18:00", "Nov-Feb", "Dec 25 off" or "Dec 24-Jan 02": such places used to be left out of the Open now filter. Public and school holidays still can't be known offline and count as ordinary days.
- **Tap the tab you're on to go back to the top.** Saved, Downloads and More scroll back to the top; Downloads also leaves the map list of the download server; Map goes back to your position (once MapsCtrl may see it).

### Fixed
- **A "geo:" link opens at the zoom it asks for.** "geo:62.15,-6.95?z=11" opened at street level, like every other link; the link's zoom is now used (links without one open as before).
- **A route is shown whole.** A route running north to south could have its start under the planning card and its destination under the route card. The overview now fits the route between the two cards as tall as they really are, with room for the pins.
- **The "Show my position" button is never squashed.** With a tall place sheet there wasn't room for all the map buttons and the last one was cut to a sliver. When room is short the zoom buttons step aside first (pinch or double tap still zooms), then the layers button; the position button always stays whole.
- **Hillshading no longer draws the sea floor.** The elevation data also holds sea depths, and the drop from the coast to the sea bed was drawn as a dark, stair-stepped band in the water (seen clearly off Monaco). Everything below sea level now counts as sea level and the cells at the water's edge are left unshaded; dry land below sea level, such as the Dead Sea shore and Death Valley, keeps its shading. Still open: where the elevation data itself is coarse (north of 60°, the Faroe Islands for one), hillsides are still shaded in blocks that reach into narrow fjords.
- **MapsCtrl could close when you left it while the map was still drawing.** Leaving the map (or changing its style, maps or hillshading) freed the map symbols while a tile was still being drawn with them, and Android then closed the app. Seen once on the test phone with hillshading on; the symbols are now freed only after the last tile is done.
- **The tab and the open place survive a change of language or text size.** Android rebuilds the screen then, and MapsCtrl went back to the Map tab with the place sheet closed.
- **No button label is cut short.** "Route to", "Add maps", "Import .map" and the GPX buttons were shortened to a few letters with large text or in German and French ("R…", "Karten hi…"); buttons that don't fit side by side now go one below the other. "Set as work" no longer breaks in the middle of a word.
- **Large text: the map scale stays readable.** At the largest text size the scale's label broke into one character per line; the scale keeps its width now and the map credit gives way.
- **"1 routing tile"** instead of "1 routing tile(s)", in all four languages.
- **"1 more detail"** instead of "1 more details" in the place sheet, in all four languages; the extra OpenStreetMap details start with a capital ("Stars: 3").
- **The map's title row sits at the same height as on the other tabs,** so the wordmark and the You button don't jump when you switch tabs.

### Privacy and security
- **Copied places and coordinates are marked sensitive,** so Android keeps them out of the clipboard preview.
- **The keyboard is asked not to learn what you type** in MapsCtrl's text fields (searches, addresses, coordinates).
- **Releases are now also signed with APK Signature Scheme v3,** with the same key: this version installs as a normal update.
- Each build now checks the app's permissions against a fixed list, its libraries against the OSV vulnerability database, and that the app writes nothing to the system log.

### Smaller download
- The app only carries its own four languages (the libraries' texts in some eighty other languages are left out): the APK is about 0.3 MB smaller.

### Documentation
- BRouter's licence text is now in the repository (`brouter/LICENSE`), where the README already pointed.

## v0.16.2 (2026-12-16)

Checked on a phone (Android 17) without downloaded maps and with location denied: the map screen, You and Settings, Back, large text and display size, and landscape. Search, routing and navigation need a downloaded map and were not checked on the phone.

### Fixed
- **The map buttons are never covered.** With large text (or a long place sheet) the "no maps" card or the place sheet could cover the zoom and location buttons; they now sit in the space between the top bar and what is at the bottom.
- **A "geo:" link is taken once.** MapsCtrl took the link it was opened with again whenever its screen was recreated (after a change of language or text size, or when coming back after Android closed it in the background); each link is now taken exactly once.
- **Large text and display size: every tab fits.** The selected tab's label now gives way (it is left out when it doesn't fit whole) instead of pushing the last tab out of the bar; the bar no longer adds a second side margin. The tab keeps its name for TalkBack.
- **Settings switches show their whole explanation** instead of cutting it after three lines.
- **Empty and error messages stay clear of the tab bar** and scroll when they don't fit.
- **Landscape: You, Settings and Licences keep clear of the navigation buttons and the camera cutout.** The background still runs edge to edge.
- **Quick double Back can't leave an empty screen** (Back is ignored while a screen is still opening, and never closes the first one).
- **No stale font credits.** Licences no longer lists Space Grotesk and JetBrains Mono: since 0.16.0 the app uses your phone's fonts.

### Documentation
- README: the Ctrl series table now lists DiagCtrl, the new offline phone test and report app. Docs only; the app itself is unchanged.
- README: the Ctrl series table now lists AuthCtrl, the new offline two-factor authenticator (TOTP, HOTP, Steam, Yandex and mOTP codes in an encrypted vault, with Aegis-compatible backups). Docs only; the app itself is unchanged.
- README: MapsCtrl bundles no fonts, so the font licence note and file are gone.

## v0.16.1 (2026-12-04)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Fixed
- **The bottom bar is blurred again, like in the other Ctrl apps.** The map, the route and navigation panels and the other tabs now show through the tab bar softly blurred; before, the bar was only a flat translucent tint because nothing on this screen was set up to be blurred. With "Reduce transparency" on, the bar stays solid as before.

## v0.16.0 (2026-12-04)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### New
- **A hidden easter egg.** Zoom the map all the way out and the world says hello.

### Changed
- **System fonts only.** The app no longer bundles its own fonts: numbers, IDs and other fixed-width text now use your phone's built-in monospace font, and everything else uses the system font as before. The app is a little smaller too.

## v0.15.0 (2026-12-04)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Changed
- **New look: Ctrl Tonal.** The background glows are gone. Every screen is built from deep, dark tones in one colour family (soft light ones in light mode), with cards as solid rounded blocks one tone above the background instead of glass.
- **Colours follow your wallpaper.** With "Colour from wallpaper" on (the default), the background, cards, text tones and accent all come from your wallpaper. Turn it off in Settings and the same tones are worked out from the app's own colour instead.
- **Buttons and the selected tab** use the accent: main buttons are filled with it, and the selected tab sits on a soft pill of a deeper accent tone instead of a white (or black) pill.
- **Tab bar** is more see-through over the screen content, in the new bar tone. "Reduce transparency" in Settings makes it solid.
- **Switches** are one solid accent colour when on (no more two-colour gradient).

## v0.14.0 (2026-12-03)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### New
- **New look: Ctrl Island.** Cards and settings lists now sit in frosted-glass islands with rounded corners and a thin edge, over a true-black (or light) background with soft glows in two colours. Text inside cards keeps clear of the edges.
- **New app icon.** A drawn folded map with a pin on a tile that follows your phone's theme: light in light mode, dark graphite in dark mode. With themed icons turned on, it takes your system colours like the other icons.
- **Reduce transparency** (Settings): turns the glass into solid panels and switches off the blur, if you find it easier to read or want to save a little battery.

### Changed
- **Colours from your wallpaper are now on by default.** The accent and the second glow colour come from your wallpaper (Material You). To keep the app's own sky blue, turn off "Colour from wallpaper" in Settings; if you had turned it off before, it stays off.
- **Switches** run from the accent into the second colour when on, the knob is white and springs across, and the phone gives a light tick when you flip one.
- **Tab bar**: the floating tab bar is glass with a thin edge, and the selected tab is a soft tint of the accent instead of a solid white (or black) pill.

## v0.13.3 (2026-12-03)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Fixed

- **The status bar over the map is fully transparent.** The map screen had a tinted strip with the app's glow behind the status bar; it's gone, so the map runs right up to the top of the screen.

## v0.13.2 (2026-12-03)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Fixed

- **Text and icons are readable again.** The previous version made screen backgrounds see-through to show the glow, and on those screens text and icons without their own colour, such as screen titles, list names and top-bar icons, fell back to black on the dark background. They use the theme's text colour again.
- **No more bright blocks in lists.** Every row drew its glow past its own edges, so the rows stacked their glow on top of each other and the top of a list showed a bright, hard-edged block of colour. Each row now draws only its own part of the glow, so the glow looks the same as on the rest of the screen.
- **Labels above the big number are no longer cut off.** The first and last letters of the small labels at the top of the main card (for example the label on the left and the sort order on the right) were clipped by the card's rounded corners, left over from when the card had a box.

## v0.13.1 (2026-12-02)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Fixed

- **The glow on every screen.** Screens, top bars, tab rows and the lock screen used to paint a plain background over the accent glow, so it only showed on some screens, or only behind the status bar. They now draw the same glow, lined up with the rest of the app, so it looks the same everywhere and nothing shows through when a list scrolls under a top bar.
- **A softer status bar over pictures.** The layer behind the clock is now slightly see-through (92%), so over a backdrop or artwork it reads as a soft shade rather than a solid band, while text that scrolls under it stays hidden.

## v0.13.0 (2026-12-02)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Changed

- **The status bar follows the theme.** The strip behind the clock and icons now shows the app's soft accent glow over its background instead of plain black (or white), and lists scroll softly under it instead of stopping at a hard edge.

## v0.12.0 (2026-12-02)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Changed

- **Your phone's own font.** All text now uses your phone's system font (Roboto, or the font your phone maker uses) instead of the bundled Instrument Sans, so the app matches the rest of your phone. Numbers and code keep JetBrains Mono. The app is a little smaller because it no longer carries its own font.
- **A floating tab bar.** The tab bar at the bottom is now a rounded pill only as wide as its tabs, centred, slightly see-through with a soft shadow and no outline. The selected tab is a round white pill (black in light mode) with its name; the others show just their icon.
- **A smaller tab title.** Each tab's title is now 24-point semibold instead of the big bold heading, and sits right under "MapsCtrl", so lists start higher on the screen.
- **Icons in small tiles.** Icons in lists and settings sit in small rounded grey tiles, and grey icons are drawn in the text colour so they're easier to see.

## v0.11.1 (2026-12-02)

Built and checked by CI only: not yet run on a phone when it was published.

### Fixed

- **"Colour from wallpaper" now reaches every control.** With the switch on, standard controls such as loading spinners, text cursors and selections, sliders and date or time pickers also take your wallpaper's colour instead of staying in MapsCtrl's own colour.

## v0.11.0 (2026-12-02)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### New

- **Colour from wallpaper.** A new switch in Settings, "Colour from wallpaper", lets MapsCtrl use your wallpaper's colour (Material You) as its accent instead of its own, for the glow, switches, highlights and anything else in the accent colour. It's off by default; black, white and the rest of the look stay the same.

### Changed

- **No more boxes.** Lists, settings groups, cards and stat tiles no longer sit in grey boxes: everything is straight on the background, separated by spacing and thin lines, like AdCtrl.
- **The big card at the top is no longer a coloured box.** Its big number and text now sit straight on the background in white (black in light mode), with the accent kept for highlights.
- **A simpler header.** The top of each tab shows "MapsCtrl" small and grey instead of the capitalised wordmark.
- **Main buttons are white pills** (black in light mode), like in the other Ctrl apps.

## v0.10.0 (2026-12-02)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Changed

- **A new look: Pulse.** MapsCtrl gets the calmer, more modern design that AdCtrl got first, replacing the violet "Signal" look. Dark mode is now pure black with deeper, borderless cards; light mode is a soft cool white. Dark or light still follows your phone.
- **A colour of its own.** MapsCtrl's accent is now sky blue instead of violet, so each Ctrl app is easy to tell apart while they all share the same look.
- **A soft glow.** A faint sky blue glow sits behind the top of the screen.
- **The selected tab is a white pill** (black in light mode) in the tab bar, instead of a violet one.
- **Main buttons are white pills** (black in light mode) instead of violet rounded rectangles.
- **Rounder controls.** Switches, chips, small buttons and the profile picture are now fully round.
- **A new font.** Text uses Instrument Sans instead of Space Grotesk, and small labels use it too instead of a monospaced font, so the app reads more calmly.
- **Cards no longer have outlines**; they stand out from the background by their colour alone.

## v0.9.0 (2026-11-22)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Security

- **App lock.** MapsCtrl now has the same app lock as the other Ctrl apps: **Settings > Privacy > App lock** (off by default) asks for an app PIN of 6 to 12 digits, separate from your phone's PIN, every time you open MapsCtrl. You can add fingerprint unlock (only strong biometrics; the PIN is still needed after a restart and at least every 72 hours), change the PIN, and choose under **Lock again** when it locks after you leave the app (as soon as you leave, after 1, 5 or 15 minutes, after 1 hour, or only when the app restarts). Wrong PINs make you wait: 30 seconds after 5 tries, doubling up to 15 minutes, also across restarts. While the lock or a PIN screen is showing, MapsCtrl can't be screenshotted, other apps' floating windows are hidden, and the recent apps view shows a blank card while the lock is on.
- **The lock covers the screens only.** Navigation keeps going while MapsCtrl is locked: the navigation notification, spoken directions, rerouting, the speed warnings, track recording and ETA sharing all carry on. Unlocking takes you back to the map (with the navigation still running); the map is set up again after each unlock.
- **Forgot PIN?** on the lock screen first asks for your phone's own screen lock (PIN, pattern, password or fingerprint), so someone who only has your unlocked phone in hand can't reset it. If your phone has no screen lock, the confirmation dialog alone is used. Resetting **deletes your saved places (Home and Work included), tracks and recent searches**, resets MapsCtrl's settings (the ETA sharing server and topic too) and turns the lock off. Downloaded maps, search, routing and terrain data stay. The dialog says so before you confirm.
- **Hide in recent apps** is new under **Settings > Privacy** (off by default, like **Hide in screenshots**): the recent apps view shows a blank card instead of the map.
- **MapsCtrl starts hidden from screenshots** until your saved settings have been read (a fraction of a second), so "Hide in screenshots" can't miss the first frames after a start.
- **Restoring a settings file can only make privacy stricter.** A file can now never turn ETA sharing on (only off), and if it has a different ntfy server than this phone, ETA sharing is turned off so your topic and arrival times never go to a server you haven't checked; the confirmation now shows that new server in full. Turn sharing on again in Settings after checking it. "Hide in screenshots" and the new "Hide in recent apps" can only be turned on by a file, "Keep recent searches" only off, and the app lock's "Lock again" time only made shorter. The app lock itself and its PIN are never in a settings file. Files made by this version also contain "Hide in recent apps" and "Lock again".

### Fixed

- **A broken `geo:` link can no longer close MapsCtrl.** A link from another app or a web page with a stray `%` in it (for example `geo:0,0?q=100%` or a search text like "50% korting") made MapsCtrl close straight away. Such links now open normally: valid parts are read, and anything that isn't valid is kept as typed.
- **ETA sharing now works for every destination.** A destination name with accents or emoji ("Liège", "Café …", "Dübendorf") made every ETA message fail without any message on screen, because Android refuses non-ASCII text in the way the title was sent. The title now goes along in the request's address, which ntfy reads the same way, so the message arrives with the right title. **Send a test message** in Settings uses the same way.
- **Map downloads keep going when you leave the app.** A map, search data, routing data or terrain download used to stop or fail (timeout) once MapsCtrl was in the background or the screen turned off. While a download runs MapsCtrl now shows a **Downloading maps** notification with the progress, and Android lets the download finish in the background. The notification goes away a moment after the last download ends. Android 15 limits this kind of background work to 6 hours a day; after that it stops. If you haven't allowed MapsCtrl's notifications, Android may only show it in the list of running apps in the quick settings.
- **A continued download can no longer mix two versions of a file.** When a download was interrupted and continued later, and download.mapsforge.org or brouter.de had published a new version in between, the new file's end could be glued to the old file's start, giving a broken map or routing file. MapsCtrl now remembers which version a partial download is and only continues it when the server still has that version; otherwise it starts over.
- **Place names from LijnCtrl's walk hand-off show properly.** A name like "Gent Sint-Pieters" showed as `Gent%20Sint-Pieters` on the pin, and a name with brackets such as "Station (perron 5)" was cut off at the first ")". Both now show in full.
- **The notification says "Recording a track" again after navigation ends.** When you stopped navigating while recording a track with MapsCtrl in the background, the notification kept saying "Navigating". It now switches to "Recording a track".

### Changed

- **Recent searches are saved less often.** Each place you picked from search used to write and re-encrypt the whole saved-places file (all places and all recorded tracks) straight away. The recent list still updates on screen immediately, but the file is now written 5 seconds later (once for several picks in a row), with the next other change, or when you leave the app. Nothing changes in how the list looks or where it's kept.
- **Settings** on the You page now mentions the app lock in its description, and **Privacy** in Settings has the app lock rows, Hide in screenshots, Hide in recent apps and recent searches together.

## v0.8.2 (2026-11-22)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Removed

- **The Demo drive is gone.** Builds made on a computer (never the release you install) had a **Demo** button next to **Start** in the route panel that drove a pretend position along the route, showed "Demo" on the navigation card, and let you follow a saved track without the location permission. The button, the pretend driving and the "Demo" label are gone, and every build now asks for the location permission before navigating or following a track, as the release always did. The note under Start that navigation follows your position (when the route was planned from another start point) now shows in every build, as it always did in the release.
- **No more warnings in Android's log.** MapsCtrl wrote a line to the phone's system log when a search file couldn't be opened or a search in it failed. Both lines are gone; nothing changes in how search behaves (a file that can't be read is still skipped, a failed search still finds nothing in that file).
- **Log lines are stripped from the release build.** The release build already removed debug, verbose and info log lines; it now also removes warning, error and other log lines, so anything a library writes to Android's log, or a log line that sneaks in later, doesn't end up in the app you install.
- Nothing else changes.

## v0.8.1 (2026-11-21)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Fixed

- **Quotes back in two search messages.** In English, "Search data" in the "no search data" message and "pharmacy" in the "nothing found" message lost their quote marks (Android drops unescaped quotes). They show again.
- **Wheelchair access in your language.** A place's wheelchair detail showed OpenStreetMap's English value ("Wheelchair access: yes"). The usual values (yes, no, limited, designated) now show in Dutch, French or German too; anything unusual is still shown as the map has it.
- **Scale bar in miles uses your decimal separator.** With imperial units the map's scale bar wrote "0.5 mi" with a point in every language; it now follows the phone's number format ("0,5 mi").

## v0.8.0 (2026-11-21)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### New

- **MapsCtrl in French and German, following the phone's language.** Every screen, message and setting now also comes in French (polite "vous" form) and German (informal "du"), next to English and Dutch. Android's per-app language setting (Settings > Apps > MapsCtrl > Language) now offers all four. Translated by Claude and checked by script for missing strings and placeholders; not yet read through by a native speaker or run on a phone. This includes the spoken turn directions ("Dans 300 mètres, tournez à droite", "In 300 Metern rechts abbiegen"), which the phone's text-to-speech reads in French or German when it has a voice for that language; the in-app "Test the voice" button speaks a sample.

## v0.7.0 (2026-11-21)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### New

- **Moped routes.** Route planning has a new **Moped** mode for a Belgian class A moped (bromfiets klasse A, at most 25 km/h). It follows MapsCtrl's own routing profile (`moped.brf`, written for this version on the structure of the car profile): it takes the cycle path where a road has one mapped next to it (the wegcode, art. 9.1.2, says class A mopeds must use a rideable cycle path), uses cycle paths unless the map closes them to class A mopeds, never uses motorways or motor roads (art. 21.1 and 22.1), stays off footways, pedestrian streets and paths unless the map opens them to mopeds, and skips roads closed to mopeds or to motor vehicles. Times are worked out for 25 km/h. OpenStreetMap in Belgium tags class A mopeds as `mofa` and class B as `moped`; the profile reads both. Under every moped route MapsCtrl says plainly that it can only go by the map data and that the local rules and road signs come first. Moped can also be picked as the default travel mode in Settings. The profile was checked on a computer with the same routing engine (it loads, and sample roads get the access described here); it has not been ridden.
- **Route options: avoid toll roads, motorways, unpaved roads and ferries.** **Route options** under the travel modes opens the switches that the travel mode's routing profile has: car avoids toll roads, motorways and unpaved roads (the car profile has no ferry switch); moped avoids unpaved roads and ferries; bike and foot avoid ferries. The choices are kept for next time, the route is worked out again straight away, and the line under the modes says what's being avoided. When there's no other way, a route can still use them.
- **Stops on the way.** **Add a stop** in route planning adds a stop from search or a point you tap on the map (up to five). Each stop can be moved earlier or removed. The stops are shown on the map, navigation says "Stop reached" when you pass one, and a reroute goes through the stops still ahead.
- **Other routes.** **Other routes** under a route asks the router for up to two more. Each one appears as a card with its time and distance; tap one to pick it (it's drawn in violet, the others in grey) and **Start** navigates along it. They're only worked out when you ask, since each takes another run of the router.

- **Elevation profiles.** Under a planned route, **Elevation** shows the climb and descent; tap it for the profile with the lowest and highest point. The heights come from the routing data on your phone, so this works offline. Tapping a saved track now opens a sheet with its length, its time (for recorded tracks) and its elevation profile when the track has heights. GPX import now keeps the heights (`<ele>`) of tracks and routes, and GPX export writes them back; tracks recorded on the phone have no heights yet. The heights are kept in the same encrypted file as before.
- **Follow a GPX track.** The track sheet (tab **Saved**, tap a track) has **Follow**, with a choice of car, moped, bike or foot. The track is shown like a route: distance and estimated time left (from an average of 50, 25, 16 or 4.5 km/h), arrival time, and your trip statistics: distance ridden, moving time, average and top speed, how far along you are and, when the track has heights, the climb still ahead. There are no turn directions and no rerouting; when you leave the track MapsCtrl says so once (and again when you're back on it), and "Off the track" shows until you are. **Show on map** in the same sheet does what tapping a track did before.
- **Over-speed alert.** **Settings > Navigation > Over-speed alert** (off by default): while navigating or following a track, a beep and a spoken "You're going too fast" when you go faster than the road's speed limit plus a margin you choose (0, 3, 5 or 10 km/h), and a red "Too fast" bar while you are. It needs three position fixes in a row over the limit (a GPS jump doesn't count), and comes again only after you've been back under the limit and at least 30 seconds have passed. In moped mode the limit is never more than 25 km/h, also where the map has no limit. Elsewhere it only works where the map data knows the limit. Muting the voice in navigation also silences the beep.
- **Home and Work, and recent searches.** A place's sheet has **Set as home** and **Set as work** (the place is saved if it isn't yet; tap again to take the role off). With nothing typed, the search screen shows Home and Work as one-tap shortcuts that plan a route there, and the places you picked from search results under **Recent** (the last 15), with **Clear**. Recent searches are kept in the same encrypted file as your saved places (`saved.json`), not in the settings. **Settings > Privacy > Keep recent searches** turns them off, which also forgets the list.
- **Open now.** The search screen has an **Open now** chip: with it on, only places that are open right now by their OpenStreetMap opening hours are shown (in the list and on the map). The hours are read on the phone, offline. MapsCtrl understands the usual forms (weekdays and ranges, several times a day, times past midnight, `off`, `24/7`, later rules replacing earlier ones); public holidays are skipped as if today were not one, and hours with months, dates, sunrise or comments are taken as unknown. Places with unknown or no hours are left out while the filter is on. Search results and the place sheet now also say "Open now" or "Closed now" where the hours can be read.

- **Back up and restore settings.** **Settings > Back up and restore** saves MapsCtrl's settings to a small JSON file in a place you pick, and restores them from one. Restoring first lists the settings that will change and asks. Not in the file: your ntfy topic (anyone who knows it can read the topic, so it's treated like a password), where the map was last, and your saved places, tracks and recent searches (places and tracks go to GPX in Saved). A restore never turns "Hide in screenshots" off, never turns ETA sharing on when this phone has no ntfy topic, only accepts an `https://` ntfy server, and ignores values it doesn't know. A file from a newer MapsCtrl is refused with a message.

- **MapsCtrl in Dutch.** The whole app now follows your phone's language: with the phone set to Dutch, every screen, message and spoken direction is in Dutch (informal "je"), including everything new in this version. There is no language picker in the app; Android chooses. Units, technical names and the app name stay as they are. Spoken directions use your phone's text-to-speech in the same language, as before. The names given to unnamed tracks and routes in a GPX file ("Track 1", "Route 1") now come from the translations too.

## v0.6.0 (2026-11-21)

Built and checked by CI only: nothing in this release had been run on a phone when it was published. It is the first release built with the new build tools (Android Gradle Plugin 9, stricter code shrinking), so update over your installed version and check that your data and settings are still there.

### Changed

- **Recording a long track stays fast.** For every new point of a recording MapsCtrl made a fresh copy of the whole track so far, so a long ride cost more and more work per point (a 100 km ride is about 20,000 points). The recording now grows in place and the map and the Saved tab are handed a view of it instead of a copy. The length shown under "Recording now" on the Saved tab is added up as the points come in, instead of being measured over the whole track again each time. The saved track, its points and its times are the same as before.
- **The compass is switched off while you ride.** While navigating (and in compass mode), the compass sensor ran the whole time, although above walking pace the map already takes your direction from the GPS and ignored the compass. The sensor is now switched off above about 22 km/h and switched on again below about 14 km/h, well before the compass is used again (below about 5 km/h). If you brake so hard that the compass is needed before it has given its first reading, the map keeps your last GPS direction until it has, so it doesn't swing north for a moment. On foot and when cycling slowly nothing changes. A phone without a compass behaves exactly as before.
- **Downloaded maps are opened in the background at start.** Opening each downloaded map file (reading its header) happened on the main thread while the map screen was being set up; with several country maps that could hold up the first frame. It's now done on a background thread just before the map is built. The map that appears is the same.
- **Speed cameras along a route are matched in the background.** When navigation starts (and after a reroute), every speed camera from your search data near the route was matched against the whole route on the main thread, which could make the screen stutter for a moment on a long route. That now happens on a background thread; the warnings are the same.
- **The voice engine is let go when a trip ends.** After your first navigation, MapsCtrl stayed connected to the phone's text-to-speech engine until Android closed the app. It now disconnects when you end navigation and connects again when the next trip starts (or when you tap "Test the voice"), exactly like the first trip after opening the app. Ending navigation also hands back the audio focus straight away, so music that was turned down for a sentence that got cut off goes back to normal volume.
- **Newer build tools and libraries; nothing changes in how MapsCtrl looks or works.** MapsCtrl is now built with the current stable toolchain: Android Gradle Plugin 8.11.1 → 9.5.1, Gradle 8.14.3 → 9.9.2, Kotlin 2.2.0 → 2.4.21 (with its Compose and serialization compiler plugins) and Compose BOM 2025.07.00 → 2026.09.00 (Compose 1.12.1, Material 3 1.4.0). The libraries move to the versions the newest Ctrl apps use: activity-compose 1.10.1 → 1.13.0, core-ktx 1.16.0 → 1.18.0, lifecycle 2.9.1 → 2.10.0, navigation-compose 2.9.1 → 2.9.8, datastore-preferences 1.1.7 → 1.3.0, kotlinx-serialization-json 1.9.0 → 1.13.0 and kotlinx-coroutines-android 1.10.2 → 1.11.0. Mapsforge (0.25.0), the bundled SQLite (2.6.2) and the BRouter routing core built from source stay as they are. No library was added, and the app is still Google-free (CI checks it).
- **Compiled against the Android 17 SDK.** Compose 1.12 needs `compileSdk` 37, so that goes from 36 to 37. The Android versions MapsCtrl runs on and targets are unchanged (`minSdk` 35, `targetSdk` 36), so Android treats the app exactly as before.
- **The app is shrunk by a newer R8.** Android Gradle Plugin 9 compiles Kotlin itself (the separate Kotlin Android plugin is gone from the build files) and brings the R8 version that understands Kotlin 2.4. MapsCtrl's own keep rules are unchanged. The newer R8 shrinks more strictly than the old one, so the release build needs a check on a phone before the next release.
- The checksums Gradle verifies every download against (`gradle/verification-metadata.xml`) were regenerated on CI for the new versions. Built and checked by CI only; not yet run on a phone.

### Project

These three change how MapsCtrl is built on GitHub, not the app itself.

- **The signing key is no longer available to the build.** Until now the release key and its passwords were present in the same GitHub Actions job that runs Gradle, so any build plugin or library could in principle have read them. The build job now has no secrets at all and produces an unsigned APK. A separate job, which checks out no code and runs no Gradle, signs it with `apksigner`, and then refuses to hand it on unless it is signed by exactly the certificate published in SECURITY.md and README.md and its contents are identical to what the build job made. The key and the signature scheme (v2) are the same as before, so updates install as usual. The release step itself has not run with the new workflow yet; the next release is its first use in this repo (the same workflow already published a release of DateCtrl).
- **The build checks that the published fingerprint and the enforced one are the same.** If `build.yml`, SECURITY.md and README.md ever disagree about the signing certificate, the build fails.
- **Builds no longer use a saved Gradle cache, and the Gradle plugin portal is no longer a plugin source.** Other Ctrl apps had builds fail with "Dependency verification failed ... from repository Gradle Central Plugin Repository", and keep failing until the caches were deleted by hand. The cause was found on DateCtrl: when Maven Central can't be reached for a moment, Gradle takes the Kotlin plugin "marker" file from the plugin portal instead, the portal serves a different file under the same name, verification rightly refuses it, and the failed run then saved that state as the cache for every later run. Now every build and the weekly code scan start from a clean Gradle home, and `settings.gradle.kts` lists only Maven Central and Google's Maven for plugins; everything the build needs is there. Dependency verification itself is unchanged and as strict as before. Builds take a minute or two longer.

## v0.5.0 (2026-11-20)

**This release encrypts some of what the app stores on the phone. An older version cannot read it afterwards, so export or back up anything you need before you update (details below).** Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Security

- **Your saved places and tracks are now encrypted on the phone.** The file that holds them (`saved.json` in MapsCtrl's private storage: every saved place with its name, note and position, and every recorded or imported track with all its points and times) is now stored encrypted with AES-256-GCM. The key is 32 random bytes made on your phone, kept in the file `data.key` next to it, and itself encrypted by a key in the phone's secure hardware (the Android Keystore, in the StrongBox chip when the phone has one) that can't be copied off the phone. It needs no PIN or fingerprint. What this protects: a copy of MapsCtrl's files taken off the phone (from a backup image, a repair shop's dump, a rooted file manager) no longer shows where you saved places or where you recorded tracks. What it doesn't: someone who can use your unlocked phone, or software that runs inside MapsCtrl itself, sees them as before.
- **Moving to the encrypted file can't lose anything.** The first start after the update reads your saved file as before, writes an encrypted copy next to it, reads that copy back from storage, decrypts it and compares it byte for byte with the original, and only then puts it in the original's place in one step. If anything goes wrong on the way (no space, the phone's secure hardware not answering, the app being closed), the original file stays exactly as it was, MapsCtrl keeps using it, and it tries again at the next start. On a phone where the secure hardware can't make a key at all, MapsCtrl keeps reading and writing the ordinary file as before.
- **If the key is ever lost, nothing is deleted.** The key lives in the phone's secure hardware, so it doesn't survive copying MapsCtrl's files to another phone. If the encrypted file can't be opened, MapsCtrl shows "Can't open your saved places" instead of the map, with **Try again**. It doesn't write anything while that's showing, so nothing is overwritten. **Start empty** (only after you confirm) moves the unreadable file aside as `saved.json.unreadable` (and the key file as `data.key.unreadable`) instead of deleting it, and lets you go on with an empty list; your maps and settings aren't affected.
- **GPX files stay normal GPX.** Export still writes an ordinary GPX file to the place you pick, and import still reads ordinary GPX. A track that's being recorded is kept in memory as before and is encrypted when you stop the recording and it's saved.
- **An older MapsCtrl can't read the encrypted file.** Don't install an older version over this one: it would show no saved places or tracks (the encrypted file stays on the phone and opens again in this version or a newer one, as long as the older version didn't save anything in the meantime: saving a place or a track there would write a new file over the encrypted one). If you want to go back, export everything to GPX first (**Saved > Export**).
- **Also safer than before:** a saved file that turns out to be damaged is now set aside as `saved.json.unreadable` instead of being overwritten by the next save, and a place can no longer be saved in the split second before the saved file has been read at start (which could have replaced the file with only that place).

**Not encrypted, on purpose:**

- **Map files, search data, routing data and terrain data** (`maps/*.map`, `poi/*.poi`, `brouter/segments4/*.rd5`, `dem/*.zip`): they're public downloads, hundreds of megabytes to gigabytes each, and the map, search and routing engines read them directly from storage piece by piece. Encrypting them would mean decrypting whole files into memory. Which regions you downloaded can therefore still be seen from MapsCtrl's files, and so can the list of installed maps (`maps/installed.json`), which says nothing the map files next to it don't.
- **The map style and routing profiles** (`theme/`, `brouter/profiles2/`): copies of files that are in the app itself.
- **Settings**, including where the map was last looking (so it opens there again), the units, the travel mode and your ntfy server and topic. The last map position is needed before the map is first drawn, and settings are read by parts of the app that must work without waiting for a key. They stay as they were.
- MapsCtrl keeps no search history, no list of recent destinations and no navigation history, so there was nothing of that kind to encrypt.

## v0.4.1 (2026-11-20)

Built and checked by CI only: nothing in this release had been run on a phone when it was published.

### Changed

- **The map opens faster.** At start the map was set up up to four times in a row: once empty, again when the list of downloaded maps arrived, again for the night style on a dark phone, and again when hillshading is on. Each time every map file was opened and the drawn tiles were thrown away. MapsCtrl now waits a moment for those three things and sets the map up once, with all of them.
- **The map style is written to storage once, not at every start.** MapsCtrl's map style and all its symbols were written to the phone's storage again every time the map was set up and every time it switched between day and night, on the main thread. They're now written once per installed build (in the background, before the map opens) and reused.
- **Moving the map is smoother.** Panning, zooming or turning the map, each new position (once a second) and each compass reading (five times a second) made the whole home screen work out its layout again. Now only the parts that show them follow them: the map buttons and scale bar follow the map, and a small invisible part feeds your position and heading to the map. Nothing looks or behaves differently; navigation still gets your position once a second.
- **Long recordings stay light.** While a track is being recorded, every new point used to redraw the line by converting and adding the whole track again; now only the new point is added to the line on the map.
- **The map stops using your position when MapsCtrl isn't on screen.** Just looking at the map kept the phone's location running after you switched to another app or turned the screen off, until Android ended the app. It now stops when MapsCtrl leaves the screen and starts again when you come back. Navigation and track recording are not affected: they keep your position going in the background with their notification, as before.

### Security

- **Written down: HTTPS only, and only the phone's own certificate authorities.** MapsCtrl already refused plain HTTP in its own code, and Android already ignores user-installed certificates for it. A network security configuration now states both, like in the other Ctrl apps, so neither can change by accident.
- **No debug logging from libraries in release builds** (verbose, debug and info log calls are removed when the app is built, as in the other Ctrl apps; MapsCtrl's own two warnings about a damaged search file stay).
- **The build checks the Gradle download** against its published SHA-256 checksum, as the other Ctrl apps already did.

MapsCtrl has no home-screen widget and no Quick Settings tile, so there was nothing to remove.

## v0.4.0 (2026-11-13)

### New

- **Street names in directions.** The next-turn card and the voice now say where you turn: "Turn left onto Rue Grimaldi", "Take the 2nd exit onto Avenue de la Costa". BRouter's routing data has no street names, so MapsCtrl finds the road you turn onto in the maps on your phone, in your phone's language when the map has it. It works offline; where a road has no name, its number is used ("onto D6007"), and where nothing fits, the instruction stays as before.
- **Public transport with Transitous.** Route planning has a new **Transit** mode: leave now, or pick a day and a time to depart at or arrive by. You get journeys with their walks, lines in their own colours, the direction, platforms (and platform changes), the number of stops, changes, delays and cancellations, and the journey you pick is drawn on the map. Journeys come from [Transitous](https://transitous.org), a free, community-run service, so this needs a connection. Only your start and destination points and the time are sent, and only when you pick Transit. **Settings > Public transport** hides it completely.
- **Hillshading.** Hills and mountains can be shaded on the map: the new **Map layers** button on the map turns it on and off. It needs elevation data, which you download per map under **Downloads > Terrain data (hillshading)**: MapsCtrl shows the size first (Monaco is one tile, about 7.5 MB) and you can delete it again. The data is from the public Terrain Tiles set (Mapzen / Tilezen on AWS Open Data).

### Not in this version yet

- Contour lines, Android Auto, live traffic.
- Turn-by-turn navigation for public transport journeys (they're shown as a plan).

## v0.3.0 (2026-11-13)

**MapsCtrl is rewritten from scratch.** Earlier versions were a reskinned copy of another maps app. From 0.3.0 MapsCtrl is its own app, with its own code, its own map style and symbols, and its own engine: maps are drawn with [Mapsforge](https://github.com/mapsforge/mapsforge) and routes come from [BRouter](https://github.com/abrensch/brouter), both running on your phone. It installs as an update over 0.2.0, with the same signing key.

### Before you update

- **Maps you downloaded in 0.2.0 must be downloaded again.** The new engine uses a different map format, so the old map files can't be used. MapsCtrl 0.3.0 starts with no maps: open **Downloads** and add your countries or regions again. If the old map files are still on your phone, Downloads offers to delete them and shows how much space that frees.
- Bookmarks from 0.2.0 aren't carried over. Export them from 0.2.0 as GPX before you update, then import that file under **Saved > Import GPX**.

### New

- **Offline maps in the Ctrl style:** neutral greys, muted water and green, white roads; violet only for your route, the selected place and your position. Day and night colours follow your phone's dark theme, or choose Always day / Always night.
- **Downloads:** browse every country and region on download.mapsforge.org, download with progress, check for updates, update and delete, and see how much space maps and routing data use. You can also import a Mapsforge `.map` file you already have.
- **Offline search** by name, address, category ("pharmacy", "fuel") and coordinates, with quick category buttons. It uses the search data that comes with each map (on by default; you can turn it off to save space).
- **Place sheet** with the category, address, opening hours, phone, website and the other details from OpenStreetMap, plus **Route to**, **Save** and **Share**.
- **Offline routes** by car, bike and on foot, from your position, a place or coordinates you type, or a point you tap on the map. The first time a route needs routing data, MapsCtrl tells you which tiles and how big they are, and downloads them only when you agree.
- **Turn-by-turn navigation** with a next-turn card, arrival time, time and distance left, your speed, the **speed limit** of the road you're on, **speed camera warnings**, **spoken directions** with your phone's own text-to-speech (offline voices work), and **rerouting** when you leave the route.
- **Saved places and tracks:** save places, record tracks (also with the screen off), and import and export **GPX**.
- **Share your ETA with ntfy** (off by default): while navigating, send your arrival time and distance left to an ntfy topic on a server you choose.
- **Open "geo:" links** from other apps.

### Not in this version yet

- Android Auto, hillshading and contour lines, public transport, live traffic.
- Turn instructions don't name streets (the routing data has no names).
- Downloads keep running while MapsCtrl is open; leave it open until a big download finishes.
