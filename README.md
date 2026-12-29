# MiniApp Runner — Headless Plugin Template

Build a tiny, icon-free **Plugin APK** for **MiniApp Runner** automatically using GitHub Actions — **no Android Studio, no laptop, and no manual coding required**.

## Even If You Don't Code — You Can Build One!
Just like vibe-coding a MiniApp in HTML/CSS/JS with an AI agent, you can package any standalone **Go**, **Rust**, or **C/C++** engine into a headless Plugin APK using an AI agent + [`headless-plugin-builder`](https://github.com/OmerKurdi79/MiniApp-Runner-Release/blob/main/skills/headless-plugin-builder/SKILL.md) and GitHub Actions — then design the entire app interface in simple HTML/CSS/JS!

## Ready-to-Install: TorrServer Plugin (One-Time Starter Build)
To help you get started right away, a **one-time starter build** of the **TorrServer** plugin is available under **[Releases → Latest](https://github.com/OmerKurdi79/MiniApp-Runner-Plugin-Template/releases/latest)** *(stored only in Releases — it is not copied when you use this template)*:
- **`arm64-v8a`** — most modern 64-bit phones & tablets
- **`armeabi-v7a`** — older 32-bit phones & Android TV / Google TV boxes

Then open **MiniApp Runner → Settings → Headless Plugins** and tap **Approve**.

> These prebuilt APKs are provided as a one-time convenience and are **not updated on a schedule**. Whenever you want a newer TorrServer release (or your own custom plugin), use this template below — GitHub Actions builds it for you automatically!

## Why Headless Plugin APKs?
- Keeps **MiniApp Runner** lean and lightweight for everyone
- **Zero launcher icons** (keeps phones & Android TV home screens clean)
- **Zero background battery usage** when idle
- **Zero permissions** required by the plugin itself
- Automatic **16 KB page-size alignment** check (compatible with both older `4 KB` TVs and new `16 KB` Android 15/16 phones)
- Unique `applicationId` (`com.omerkurdi.miniapprunner.plugin.<your-github-username>`) so custom builds never clash with each other

## Build Your Own (or Update TorrServer) in 4 Taps
1. Click **Use this template** (or **Fork**).
2. Open **Actions → Build Headless Plugin APK → Run workflow**.
3. Pick **TorrServer** (default), **or** enter your own custom engine details (`custom_plugin_id`, `custom_plugin_name`, direct `custom_binary_url`, optional `custom_default_port`), and choose your ABI (`arm64-v8a`, `armeabi-v7a`, or `both`).
4. Download the finished APK, install it, and tap **Approve** in **MiniApp Runner → Settings → Headless Plugins**.

> **Tip for future updates:** Without signing secrets, GitHub Actions creates a fresh key on each run (just uninstall the old plugin once before installing a rebuild). To update in-place without uninstalling, save your own keystore in Repository Secrets: `PLUGIN_KEYSTORE_BASE64`, `PLUGIN_STORE_PASSWORD`, `PLUGIN_KEY_ALIAS`, `PLUGIN_KEY_PASSWORD`.

## Manifest Format (`assets/plugin_manifest.json`)
```json
{
  "schemaVersion": 1,
  "id": "torrserver",
  "name": "TorrServer Engine",
  "version": "MatriX.153",
  "binary": "libtorrserver.so",
  "defaultPort": 8090
}
```
