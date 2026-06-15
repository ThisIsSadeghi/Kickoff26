<div align="center">

<img src="docs/screenshots/logo.png" alt="Kickoff26 logo" width="160" />

# ⚽ Kickoff26

Your daily companion for the 2026 World Cup — today's matches, group
standings, the knockout bracket, and your favorite teams —
one shared Kotlin Multiplatform codebase for **Android** and **iOS**.

![Kotlin](https://img.shields.io/badge/Kotlin-2.4.0-7F52FF?logo=kotlin&logoColor=white)
![Compose Multiplatform](https://img.shields.io/badge/Compose%20Multiplatform-1.11.1-4285F4?logo=jetpackcompose&logoColor=white)
![Platforms](https://img.shields.io/badge/Platforms-Android%20%7C%20iOS-2C9F45)
[![Built with KMPilot](https://img.shields.io/badge/Built%20with-KMPilot-FFB300?logo=rocket&logoColor=white)](https://github.com/ThisIsSadeghi/KMPilot)
![Status](https://img.shields.io/badge/Status-Under%20Development-orange)

</div>

---

## 📱 Screenshots

<div align="center">

| Today | Matches | Groups | Teams |
|:---:|:---:|:---:|:---:|
| ![Today screenshot](docs/screenshots/shot_home.png) | ![Matches screenshot](docs/screenshots/shot_matches.png) | ![Groups screenshot](docs/screenshots/shot_groups.png) | ![Teams screenshot](docs/screenshots/shot_teams.png) |

</div>

## 📖 About

Kickoff26 is a 2026 World Cup companion app built with Kotlin Multiplatform
and Compose, sharing one codebase across Android and iOS:

- **Today** — a daily digest: today's matches, the teams you follow, a short
  list of upcoming fixtures, and quick links to the rest of the app
- **Matches** — group-stage fixtures filterable by matchday and group, plus
  the full knockout bracket (Round of 32 → Final)
- **Groups** — standings (P/W/D/L/GF/GA/GD/Pts) and fixtures for each group,
  switchable via a group-letter pill row
- **Teams** — every tournament team grouped by group, with a favorite toggle
  shared with Today's "Following" section
- **Settings** — language (English/فارسی), theme (system/light/dark), match
  time zone, and app info

> 🚧 **Under active development.** Today, Matches, Groups, Teams, and Settings
> are implemented and live on real `worldcup26.ir` data. Match/group/team
> detail screens and stadium info are planned next.

## ✨ Features

- 📅 **Today** — daily digest of today's matches, followed teams, and upcoming fixtures
- ⚽ **Matches** — group-stage fixture browser + knockout bracket (R32 → Final) with live scores
- 🏆 **Groups** — per-group standings table and fixtures (A–H)
- ⭐ **Teams** — full team roster by group with favoriting, shared with Today
- ⚙️ **Settings** — language, theme, and time zone preferences, plus about/links
- 🌍 **Bilingual** — English / فارسی with RTL support
- 🎨 **World Cup green/gold theme** via a shared design system

## 🚀 Powered by KMPilot

Built on **[KMPilot](https://github.com/ThisIsSadeghi/KMPilot)** — a Compose
Multiplatform + Clean Architecture starter that scaffolds features, enforces
architecture, and ships an AI-assisted ([Claude Code](https://claude.com/claude-code))
workflow. Every module and convention here comes from KMPilot; see
[`CLAUDE.md`](CLAUDE.md) for the conventions.

## 🧰 Tech stack

| Area | Choice |
|------|--------|
| Language | Kotlin 2.4.0 |
| UI | Compose Multiplatform 1.11.1 |
| Targets | Android, iOS (arm64 + simulator) |
| Networking | Ktor 3.5.0 |
| DI | Koin 4.2.1 |
| Navigation | Compose Navigation 2.9.2 |
| Async | Coroutines + Flow |

## 🙏 Acknowledgements

**World Cup 2026 data** is powered by the open
[worldcup2026 API](https://github.com/rezarahiminia/worldcup2026) by
**[Reza Rahiminia](https://github.com/rezarahiminia)** — thank you for building
and sharing it. 🏆

---

<div align="center">

⚽ **Kickoff26**

</div>
