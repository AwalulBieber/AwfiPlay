# AwfiPlay Web

Responsive web companion for AwfiPlay. This version lives in `web/` and does not modify the Android app.

## Run locally

Serve this directory over HTTP (service workers and PWA install require localhost or HTTPS):

```bash
cd web
python -m http.server 8080
```

Open `http://localhost:8080`.

## Deploy

For Vercel, set **Root Directory** to `web`, framework preset **Other**, build command empty, output directory `.`. The `api/youtube.js` route is a Node.js serverless function.

## Connected functionality

- Search requests are sent through a server-side InnerTube adapter using the WEB client for videos and WEB_REMIX for music metadata.
- Search results are normalized into a common card format and opened using YouTube's privacy-enhanced embed player.
- Watch history and Watch Later are stored locally in this browser.
- Responsive monochrome interface and installable PWA shell.

## Current limitations

- The home screen currently requests a trending-style search query; it is not yet the Android app's personalized FlowNeuro feed.
- InnerTube is an unofficial, undocumented YouTube interface. YouTube can change it, rate-limit it, or block requests; availability is not guaranteed.
- This first web adapter covers search metadata only. It does not yet port Android stream extraction, Shorts stream resolution, synced lyrics, downloads, subscription feeds, account sync, comments, or Android's local recommendation engine.
- Playback uses YouTube Embed, so videos that disallow embedding or are region/account restricted may not play.
- Offline mode caches the app shell only, not media.
