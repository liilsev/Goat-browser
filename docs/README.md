# Goat Browser documentation

## Feature lookup

| Feature | Start here | Owns |
| --- | --- | --- |
| Browsing and gestures | [`browsing/README.md`](browsing/README.md) | WebView runtime, address flow, commands, recall, Link Peek, browser actions |
| Custom workflows | [`browsing/custom-workflows.md`](browsing/custom-workflows.md) | Ordered browser actions, link inputs, surface bindings and backup |
| Platform engines | [`browsing/platform-engines.md`](browsing/platform-engines.md) | Shared Kotlin contracts, Android Gecko/WebExtensions, iOS WKWebView/Toppings and Liquid Glass |
| Tabs and profiles | [`tabs-and-profiles/README.md`](tabs-and-profiles/README.md) | Tab lifecycle, previews, persistence, snoozing, profile isolation |
| Constellations | [`browsing/constellations.md`](browsing/constellations.md) | Profile-local semantic page map, on-device embeddings, model download and graph UI |
| Trails | [`candy-trails/README.md`](candy-trails/README.md) | Journey graph, history reconciliation, forks, persistence, graph UI |
| Site Capsules | [`site-capsules/README.md`](site-capsules/README.md) | Capsule model, navigation boundary, profile ownership, shortcuts |
| Reader Studio | [`reader-studio/README.md`](reader-studio/README.md) | Extraction, reader sessions, local library, speech |
| RSS feeds | [`rss/README.md`](rss/README.md) | Feed discovery, subscriptions, refresh notifications, widget, Reader Studio handoff |
| Feeds and library | [`feeds/README.md`](feeds/README.md) | RSS/Atom, subscriptions, inbox, shared saved articles, OPML, offline and opt-in notifications |
| Privacy protection | [`privacy-protection/README.md`](privacy-protection/README.md) | Request/cosmetic blocking, filtering rules, X-Ray, Permission Radar |
| Cloud sync | [`sync/README.md`](sync/README.md) | Self-hosted sync server, browser extension, Android integration, and E2EE protocol |

## Cross-cutting lookup

| Need | Document or source |
| --- | --- |
| Agent onboarding | [`../AGENTS.md`](../AGENTS.md) |
| Picture-in-picture agent guide | [`browsing/picture-in-picture.md`](browsing/picture-in-picture.md) |
| Google Cast agent guide | [`browsing/google-cast.md`](browsing/google-cast.md) |
| Project coding conventions | [`../.agents/skills/coding-style/SKILL.md`](../.agents/skills/coding-style/SKILL.md) |
| Product overview and build commands | [`../README.md`](../README.md) |
| Privacy and compatibility audits | [`audits/`](audits/) |
| Product screenshots | [`screenshots/`](screenshots/) |
| Sync architecture and operations | [`sync/README.md`](sync/README.md) |
| Promotional artwork and video | [`promo/`](promo/), [`promo/video/README.md`](promo/video/README.md), and the `generate_*promo*` scripts in [`../scripts/`](../scripts/) |
| Release notes and What’s New | [`releases/README.md`](releases/README.md), [`../.agents/skills/release-changelog/SKILL.md`](../.agents/skills/release-changelog/SKILL.md) |
| Release implementation | [`../.github/workflows/release.yml`](../.github/workflows/release.yml) and [`../.github/workflows/publish-google-play.yml`](../.github/workflows/publish-google-play.yml) |
| Rebrand migration status | [`rebranding/GOAT_FULL_REBRAND_AUDIT.md`](rebranding/GOAT_FULL_REBRAND_AUDIT.md) |
