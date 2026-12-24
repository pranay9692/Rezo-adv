# Rezo — Liquid Glass Music Web App

A responsive, phone-optimized music web app featuring an Apple Music-inspired frosted-glass UI, Spotify-style Home feed, Apple Music New tab, full Mood & Genre box grid, real 30-second audio previews, private on-device Library, and offline/network recovery.

## Run Locally
1. Unzip `rezo-app.zip`.
2. Open a terminal inside the folder and run a quick static server:
   - `python3 -m http.server 8080`
   - Open `http://localhost:8080` in your browser.

## Deploy & Package as Android APK
1. Deploy this folder to any HTTPS static host (Vercel, Netlify, or GitHub Pages).
2. Paste your live URL into **https://www.pwabuilder.com** → **Package for Stores** → **Android** to generate an installable APK/AAB.
3. Alternatively, wrap with Capacitor:
   - `npm install @capacitor/core @capacitor/cli @capacitor/android`
   - `npx cap init "Rezo" "com.rezo.music" --web-dir=.`
   - `npx cap add android && npx cap open android`
