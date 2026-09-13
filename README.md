# Resto Stock — Inventory App for Your Father

A simple native Android app to track:
- **Current stock** of every raw material (vegetables, spices, dairy, etc.)
- **Dispatch** — items sent out to the kitchen for cooking
- **Arrival** — new stock received from suppliers
- **History** — a full log of every movement, with date/time and notes

All data is stored in a **real on-device SQLite database** (via Room), the same
way any normal Android app stores data — not browser/PWA storage. It works
completely offline and needs no internet connection. It will **not** go on the
Play Store; you install it directly on the phone ("sideloading").

---

## Two ways to build the APK

**Option A (recommended, no installs at all):** Upload this project to a free
GitHub account. GitHub's servers compile the app for you automatically, and
you download the finished, ready-to-install APK file a few minutes later.
Nothing installs on your computer. See **"OPTION A"** below.

**Option B:** Install Android Studio on your PC and build it yourself. See
**"OPTION B"** further down. Use this only if Option A doesn't work for you.

---

# OPTION A — Build in the cloud with GitHub (no installs)

## Step A1 — Create a free GitHub account
Go to https://github.com/signup and make an account (just an email + password).

## Step A2 — Create a new repository
1. Click the **+** icon top-right → **New repository**
2. Name it `resto-stock-app` (any name is fine)
3. Set it to **Private** (so no one else sees it) or Public, either is fine
4. Click **Create repository** — leave it empty, don't add a README here

## Step A3 — Upload the project files
1. On your new repository's page, click **"uploading an existing file"**
   (or Add file → Upload files)
2. Unzip the `RestoStockApp.zip` I gave you on your computer first
3. Drag the **entire contents** of the unzipped `RestoStockApp` folder
   (the `app` folder, `.github` folder, `build.gradle.kts`,
   `settings.gradle.kts`, `gradle.properties` — everything, keeping folders
   intact) into the GitHub upload box
4. Scroll down, click **Commit changes**

## Step A4 — Let it build
1. Click the **Actions** tab at the top of your repository
2. You'll see a workflow run called "Build APK" already running (it starts
   automatically once you upload). If not, click **"Build APK"** on the left,
   then **"Run workflow"**
3. Wait 3–6 minutes for it to finish (green checkmark ✅)

## Step A5 — Download the APK
1. Click on the finished run
2. Scroll down to **Artifacts** → click **resto-stock-debug-apk** to download
   it as a zip
3. Unzip it — inside is `app-debug.apk`

## Step A6 — Install it on the phone
Transfer `app-debug.apk` to your father's phone any way you like (WhatsApp to
yourself, email, Google Drive, USB). Open it on the phone — Android will ask
to allow installing from this source once — allow it, then tap **Install**.
Done — the app now sits on the home screen like any normal app, fully
offline, forever.

*(If step A4 shows a red ✗ instead of a checkmark, click into it and copy me
the error text — I'll fix the project files for you.)*

---

# OPTION B — Build locally with Android Studio

## What you need
- A Windows, Mac, or Linux computer
- **Android Studio** (free): https://developer.android.com/studio
- Your father's Android phone + a USB cable (easiest method), or a way to
  transfer a file to the phone (email to yourself, Google Drive, etc.)
- About 30–45 minutes for the one-time setup

## Step 1 — Install Android Studio
Download and install it from the link above. First launch will download some
extra SDK components — let it finish (needs internet, one-time only).

## Step 2 — Open the project
1. Unzip `RestoStockApp.zip` somewhere on your computer
2. Open Android Studio → **Open** → select the unzipped `RestoStockApp`
   folder (the one containing `build.gradle.kts` and `settings.gradle.kts`
   at its top level)
3. Let it "Sync" — the first sync can take a few minutes since it downloads
   the Android build tools. Just wait for the progress bar at the bottom to
   finish.

That's it — this project already has everything wired up (Gradle config,
dependencies, all source files), so there's no copying or editing needed.

## Step 5 — Run it once to test
Connect the phone via USB with **USB debugging** enabled (Settings → About
phone → tap "Build number" 7 times → Developer options → enable USB
debugging), then hit the green **Run ▶** button in Android Studio. The app
should install and open directly on the phone.

## Step 6 — Build the installable APK file
1. In Android Studio: **Build → Build App Bundle(s) / APK(s) → Build APK(s)**
2. When it finishes, click the **"locate"** link in the notification, or find
   it at `app/build/outputs/apk/debug/app-debug.apk`
3. Copy that `app-debug.apk` file to the phone (USB transfer, email to
   yourself, WhatsApp to yourself, Google Drive — any method works)
4. On the phone, open the file. Android will ask to allow installing from
   this source — allow it once, then tap **Install**

That's it — "Resto Stock" now sits on the phone's home screen/app drawer like
any other app, fully offline, with its own icon.

---

## Using the app
- **Stock tab** — see every item and how much is left. Tap **+** to add a new
  item (name, category, unit like kg/litre/pcs, current amount, and an
  optional low-stock alert level that highlights the item in red).
- **Dispatch tab** — pick an item, enter how much is going to the kitchen,
  optionally add a note, tap Record Dispatch. Stock reduces automatically.
- **Arrival tab** — same, but for stock coming in from a supplier. Stock
  increases automatically.
- **History tab** — a running log of everything, newest first.

## A couple of notes
- This is a debug build, which is completely fine for personal/internal use
  like this. It doesn't expire and works indefinitely.
- Data lives only on that one phone. If you ever want it backed up or synced
  across devices, that's a bigger step (needs a server or cloud database) —
  happy to help with that later if it becomes useful.
- If your father's owner later wants more people using this at once (e.g. a
  second manager on a different phone seeing the same stock numbers), that
  would need a shared backend instead of this fully-offline setup — just flag
  it and we can plan that separately.
