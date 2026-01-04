# 🎥 Parti Livestream Tracker

A lightweight Java console tool that **monitors live streams on Parti in real time**, tracks viewer count changes, and provides a **rough heuristic estimate** of real viewers vs potential bot traffic.

This project was made for fun to track livestreamers. This can be used to create Discord announcement bots and more. Hope you like it!

Discord: antodubs

---

## ✨ Features

- 🔄 **Auto-refreshing livestream monitor** (default: every 15 seconds)  
- 🟢 Detects when streams **go live**  
- 🔴 Detects when streams **end**  
- 📈 Tracks **viewer count changes** over time  
- 🤖 Estimates **real vs botted viewers** using simple heuristics  
- 🕒 Timestamped, human-readable console output  

---

## 📊 Example Output

```text
[00:15:02] 🟢 LIVE: Jamz — 120 viewers (15 real / 105 bots)
[00:15:17] 🔄 Jamz viewers: 120 → 130 (+10) | real≈16 bots≈114
[00:18:44] 🔴 ENDED: Jamz
