const CLIENTS = {
  video: {
    clientName: "WEB",
    clientVersion: "2.20261123.08.00",
    clientId: "1",
    userAgent: "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:140.0) Gecko/20100101 Firefox/140.0",
    platform: "DESKTOP",
    originalUrl: "https://www.youtube.com"
  },
  music: {
    clientName: "WEB_REMIX",
    clientVersion: "1.20261122.17.00",
    clientId: "67",
    userAgent: "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:140.0) Gecko/20100101 Firefox/140.0"
  }
};

function textOf(value) {
  if (!value) return "";
  if (typeof value === "string") return value;
  if (Array.isArray(value)) return value.map(textOf).join("");
  if (typeof value === "object") {
    if (value.simpleText) return value.simpleText;
    if (Array.isArray(value.runs)) return value.runs.map(x => x.text || "").join("");
  }
  return "";
}
function collect(node, out, seen = new Set()) {
  if (!node || typeof node !== "object" || seen.has(node)) return;
  seen.add(node);
  if (Array.isArray(node)) { for (const item of node) collect(item, out, seen); return; }
  for (const key of ["videoRenderer", "gridVideoRenderer", "compactVideoRenderer", "reelItemRenderer", "musicResponsiveListItemRenderer"]) {
    const item = node[key];
    if (!item) continue;
    const id = item.videoId || item.navigationEndpoint?.watchEndpoint?.videoId || item.overlay?.musicItemThumbnailOverlayRenderer?.content?.musicPlayButtonRenderer?.playNavigationEndpoint?.watchEndpoint?.videoId;
    const title = textOf(item.title) || textOf(item.headline) || textOf(item.flexColumns?.[0]?.musicResponsiveListItemFlexColumnRenderer?.text);
    if (id && title) {
      const thumbs = item.thumbnail?.thumbnails || item.thumbnailRenderer?.musicThumbnailRenderer?.thumbnail?.thumbnails || [];
      const owner = item.ownerText || item.shortBylineText || item.longBylineText || item.flexColumns?.[1]?.musicResponsiveListItemFlexColumnRenderer?.text;
      const duration = textOf(item.lengthText) || textOf(item.thumbnailOverlays?.[0]?.thumbnailOverlayTimeStatusRenderer?.text);
      out.push({
        id, title, channel: textOf(owner) || "YouTube",
        duration, views: textOf(item.viewCountText) || "",
        thumbnail: thumbs.at(-1)?.url || "https://i.ytimg.com/vi/" + id + "/hqdefault.jpg",
        category: key === "musicResponsiveListItemRenderer" ? "Musik" : "Video"
      });
    }
  }
  for (const value of Object.values(node)) collect(value, out, seen);
}
export default async function handler(req, res) {
  res.setHeader("Cache-Control", "s-maxage=120, stale-while-revalidate=300");
  if (req.method !== "GET") return res.status(405).json({ error: "Method not allowed" });
  const query = String(req.query.q || "").trim().slice(0, 180);
  const type = req.query.type === "music" ? "music" : "video";
  if (!query) return res.status(400).json({ error: "Parameter q wajib diisi." });
  const client = CLIENTS[type];
  const body = {
    context: { client: {
      clientName: client.clientName, clientVersion: client.clientVersion,
      platform: client.platform, originalUrl: client.originalUrl,
      hl: "id", gl: "ID", utcOffsetMinutes: 420
    }},
    query
  };
  try {
    const upstream = await fetch("https://www.youtube.com/youtubei/v1/search?prettyPrint=false", {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
        "X-YouTube-Client-Name": client.clientId,
        "X-YouTube-Client-Version": client.clientVersion,
        "Origin": "https://www.youtube.com",
        "Referer": "https://www.youtube.com/",
        "User-Agent": client.userAgent
      },
      body: JSON.stringify(body),
      signal: AbortSignal.timeout(12000)
    });
    if (!upstream.ok) return res.status(502).json({ error: "Sumber YouTube merespons " + upstream.status + "." });
    const payload = await upstream.json();
    const items = [];
    collect(payload, items);
    const unique = [...new Map(items.map(item => [item.id, item])).values()].slice(0, 30);
    return res.status(200).json({ items: unique, query, type, source: "YouTube" });
  } catch (error) {
    return res.status(502).json({ error: "Tidak dapat mengambil data YouTube saat ini.", detail: error.name === "TimeoutError" ? "Permintaan ke YouTube timeout." : "Koneksi sumber gagal." });
  }
}