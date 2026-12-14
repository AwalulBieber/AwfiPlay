# AwfiPlay Web

Responsive, installable web companion for AwfiPlay. This version lives in `web/` and does not modify the Android app.

## Run locally

Serve this directory over HTTP (service workers and PWA install require localhost or HTTPS):

```bash
cd web
python -m http.server 8080
```

Open `http://localhost:8080`.

## Deploy

Set your static hosting output/root directory to `web`. For Vercel, import this repository and set **Root Directory** to `web`; framework preset **Other**, build command empty, output directory `.`. For GitHub Pages, publish the `web/` directory using a Pages workflow or copy its contents to the Pages root.

## Current scope

- Responsive monochrome interface for desktop, tablet, and mobile.
- YouTube Embed playback for the sample video catalogue.
- Local watch history and Watch Later collection (stored in this browser).
- Installable PWA shell and cached app files for repeat/offline opening.

## Important limitations

- The home catalogue is sample data, not a live YouTube feed.
- Search filters only the sample catalogue. Live YouTube search requires a configured YouTube Data API integration and API key.
- Accounts, cross-device sync, subscriptions, comments, creator uploads, and a licensed music catalogue are not connected.
- Video playback requires internet and may be blocked for videos that disallow embedding or by regional/account restrictions.
- Offline mode caches the app shell only; it does not download/cache video streams.
