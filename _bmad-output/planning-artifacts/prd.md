---
stepsCompleted: ['step-01-init', 'step-02-discovery', 'step-02b-vision', 'step-02c-executive-summary', 'step-03-success', 'step-04-journeys', 'step-05-domain-skipped', 'step-06-innovation', 'step-07-project-type', 'step-08-scoping', 'step-09-functional', 'step-10-nonfunctional', 'step-11-polish']
inputDocuments: ['AGENTS.md']
workflowType: 'prd'
documentCounts:
  briefs: 0
  research: 0
  projectDocs: 1
classification:
  projectType: mobile_app
  domain: general
  complexity: low-medium
  projectContext: brownfield
---

# Product Requirements Document - MDD_Checkers

**Author:** Bruno Dias
**Date:** 2026-03-07
**Version:** 1.0.0

## Executive Summary

MDD_Checkers is a family-personalized checkers game for Android that replaces generic game pieces with real family member photos and names. Each piece carries a family member's face and reacts to gameplay with speech bubbles — turning a classic board game into a personal, emotional experience.

Players select from family catalogs before each match, enabling "my family vs your family" gameplay. The primary target is family use — initially the "DIAS" family (pre-loaded), with an 8-year-old nephew as the key user. The app supports single-player (vs AI) and local two-player modes with a 2D board view. Bilingual: English and Portuguese (Portugal). The architecture supports additional board games in future versions.

### What Makes This Special

No checkers app ties gameplay to family identity. The personalization layer — real faces on real pieces — transforms a commodity game into a family artifact. When a child jumps over a cousin's piece or kings their grandmother, it creates genuine laughter. The "family vs family" framing extends beyond the household: friend families, neighbor families, schoolyard rivalries — all powered by photos everyone already has on their phones. The game is the vehicle; the family connection is the product.

## Project Classification

| Attribute | Value |
|---|---|
| **Project Type** | Native Android App (Kotlin/Jetpack Compose) |
| **Domain** | Family Entertainment |
| **Complexity** | Low-Medium |
| **Project Context** | Brownfield — existing repository with source family photos |
| **Author** | Bruno Dias |
| **Version** | 1.0.0 |

## Success Criteria

### User Success

- **Instant delight:** Users see family faces on pieces and react emotionally within the first 10 seconds of gameplay
- **Zero-friction onboarding:** Name + age entry to playing a game in under 60 seconds
- **Child-friendly:** An 8-year-old navigates the full app independently — intuitive iconography, large touch targets
- **Replayability:** Users return to play across consecutive days
- **Family pride:** Users want to show the app to others

### Business Success

- **v1.0 validation:** BD and nephew play consistently for multiple days without losing interest
- **Family adoption:** At least 3 family members use the app within the first month
- **Store readiness (v1.1+):** App meets Google Play Store requirements
- **Organic sharing:** Family members share the concept with friends unprompted

### Technical Success

- **Responsive feel:** App launch to interactive board in under 3 seconds; piece moves feel instant
- **Lightweight APK:** Under 50MB including bundled assets
- **Stable gameplay:** Zero crashes during a full game; game state preserved on background
- **Bilingual:** Full EN/PT-PT toggle with zero hardcoded strings

### Measurable Outcomes

- Nephew completes a full game without asking for help
- App reaches playable state in < 3 seconds on a mid-range Android device
- AI "too easy" mode is beatable by an 8-year-old; "hard" challenges an adult
- DIAS family catalog with 12+ faces extracted from `imgs/` without manual intervention

## User Journeys

### Journey 1: Miguel's First Game (Kid vs AI)

Miguel, 8, opens the app on his tablet. He types "Miguel" and his age — the app sets difficulty to "too easy." He taps Play, sees the DIAS family on the selection screen, and laughs when he spots Avo's face on a piece. The board appears with family faces staring up at him. He taps a piece — valid moves light up. He drags Avo forward. He captures a cousin's piece — a speech bubble pops up: "Apanhei-te!" He wins his first game. "Play again" is the obvious next button.

**Reveals:** Minimal onboarding. Auto-difficulty by age. Visual move hints. Fun feedback. Instant replay.

### Journey 2: Cousins Battle (Kid vs Kid)

Miguel and cousin Matilde pick "2 Players." DIAS for both sides. The board randomizes faces — different lineup each game. They pass the tablet back and forth. Matilde captures Avo — bubble says "Nao me leves!" Portuguese because that's what Miguel set. Matilde wins. Immediate rematch. The adults gather to watch.

**Reveals:** Pass-and-play on single device. Random assignment creates variety. Language persists. Social/spectator value.

### Journey 3: Building a Rival Family (Phase 2 — Family Catalog Creation)

Miguel's friend Tomas wants his family in the game. Miguel creates "SILVA" — takes photos, app auto-detects faces, names each piece. One blurry photo fails auto-detect, so he manually crops. 8 members added in under 5 minutes. DIAS vs SILVA. Duplicates fill the remaining slots.

**Reveals:** Camera + gallery input. Auto-face-detect with manual fallback. Quick creation flow. Duplicate logic for <12 members.

### Journey 4: The Adult Relaxing (Adult vs AI)

Bruno switches to "hard" difficulty from settings. AI provides a real challenge. He loses, adjusts to "medium." Switches language to English. The family faces add warmth to a satisfying solo experience.

**Reveals:** Difficulty changeable anytime. Hard AI must challenge adults. Language switch in settings. Standalone single-player value.

### Journey 5: Error Recovery

Matilde accidentally hits back mid-game — "Leave game? Your progress will be saved." She taps "Stay." Later, battery dies. On relaunch, the app offers to resume. Camera permission denied? App explains why and offers gallery alternative.

**Reveals:** Game state save/resume. Graceful permission handling. Kid-friendly error messages.

### Journey Requirements Summary

| Capability | Journeys | Phase |
|---|---|---|
| Name/age onboarding with auto-difficulty | 1, 4 | v1.0 |
| 2D board with family-face pieces | 1, 2, 4 | v1.0 |
| Single player vs AI (4 difficulty levels) | 1, 4 | v1.0 |
| Local 2-player pass-and-play | 2 | v1.0 |
| Pre-loaded DIAS family catalog | 1, 2 | v1.0 |
| Family selection screen (pick per side) | 2 | v1.0 |
| Random piece assignment with duplicate/trim logic | 2 | v1.0 |
| Language toggle EN/PT-PT | 2, 4 | v1.0 |
| Game state save/resume | 5 | v1.0 |
| Difficulty change from settings | 4 | v1.0 |
| Graceful permission handling | 5 | v1.0 |
| Visual move hints for valid moves | 1 | v1.0 |
| Play again instant flow | 1, 2 | v1.0 |
| Simple Living Pieces (text bubbles only) | 1, 2 | v1.0 |
| Family catalog creation (camera/gallery + face-detect) | 3 | v1.1+ |
| Expression overlays on pieces | — | v1.1+ |
| Post-game summary | — | v1.1+ |

## Innovation & Novel Patterns

### "Living Pieces" — Personalized Game Characters with Personality

The core innovation: transforming static photo pieces into expressive, reactive characters. Pieces react, celebrate, and complain via text speech bubbles triggered by game events.

**MVP Implementation (v1.0):**
- 3-5 pre-set bilingual text phrases per event type (capture, kinging)
- Brief (1-2 seconds), non-blocking speech bubbles
- Lightweight — zero performance impact

**Phase 2 Expansion:**
- Expression overlays on faces (happy, nervous, proud, sad) reflecting game state
- Post-game summary: who survived, MVP, first captured
- Sideline bench for captured pieces with reactions
- Expanded phrase library

### Market Context

No existing checkers app combines family photo personalization with reactive piece behavior. The concept borrows from Tamagotchi emotional states, social gaming trash-talk mechanics, and family photo app interaction patterns. A category of one.

### Validation

- **Metric:** Do players mention piece reactions when describing the app to others?
- **Iteration:** Start with 3-5 phrases per event. Expand based on engagement.
- **Fallback:** If living pieces add too much complexity, ship with static family faces — the core emotional hook works without reactions.

## Mobile App Specific Requirements

### Platform & Architecture

| Attribute | Specification |
|---|---|
| **Platform** | Android 8.0+ (API 26+) |
| **Language** | Kotlin + Jetpack Compose |
| **Min Device** | Mid-range, 3GB RAM, quad-core |
| **Screen Sizes** | 5" phones to 10" tablets, optimize for tablet |
| **3D Engine (Phase 2)** | OpenGL ES or libGDX |
| **Offline** | 100% — zero network calls in v1.0 |

### Device Permissions

| Permission | Purpose | Fallback |
|---|---|---|
| `CAMERA` | Family photo capture (Phase 2) | Gallery picker |
| `READ_MEDIA_IMAGES` | Gallery photo selection (Phase 2) | — |
| `ACCESS_COARSE_LOCATION` | City identification for user profile | Manual entry |

No internet permission in MVP.

### Data Storage

- **Room database:** User profiles, family catalogs, game state, settings
- **Internal app storage:** Processed face images, expression overlays
- **SharedPreferences:** Language, last difficulty, active user
- All data in app sandbox — no external storage dependencies

### Implementation Details

**Face Detection:** Google ML Kit (on-device, bundled model). Detect face bounding box → crop to circle → save as piece texture. Manual pinch-to-crop fallback.

**AI Engine:** Minimax with alpha-beta pruning. Difficulty controls search depth: Too Easy (1-2), Easy (3), Medium (5), Hard (7-8). Background thread — UI stays responsive.

**Checkers Rules:** Standard international/English draughts. 8x8 board, 12 pieces per side. Mandatory captures, multi-jump chains, kinging on back row. Win: opponent has no pieces or no valid moves.

**i18n:** Android `strings.xml` per locale (`en`, `pt-PT`). All UI text, reaction phrases, and error messages localized. Language toggle with immediate UI refresh.

**Store Compliance (v1.1+):** PEGI 3 / Everyone. Privacy policy for camera/photo/location — all data stays local. COPPA: no data collection, no ads, no in-app purchases. APK signing and versioning from day one.

## Project Scoping & Phased Development

### MVP Strategy

**Approach:** Experience MVP — deliver the core emotional hook (family faces + simple living piece reactions) with minimal friction. Prove the concept by playing with family for days.

**Resource:** Solo developer (Bruno Dias). No backend. All processing on-device.

### Phase 1 — MVP (v1.0)

**Supported Journeys:** 1 (Kid vs AI), 2 (Kid vs Kid), 4 (Adult vs AI), 5 (Error Recovery)

**Must-Have:**
- Standard checkers rules (8x8, mandatory captures, multi-jump, kinging)
- 2D board with circular family-face pieces
- Pre-loaded "DIAS" catalog — faces auto-extracted from `imgs/` at build time
- User onboarding: name, age, city (coarse location), auto-selected difficulty
- AI with 4 difficulty levels (too easy / easy / medium / hard)
- Local 2-player pass-and-play
- Family selection screen (DIAS only in v1.0)
- Random piece assignment (duplicate if <12, random 12 if >12)
- Simple Living Pieces — 3-5 text speech bubbles on capture and kinging
- EN/PT-PT language support
- Game state save/resume
- Visual move hints
- Side-loaded APK
- Version tracking, author "Bruno Dias", last modification date

**Explicitly NOT in v1.0:**
- Family catalog creation (no camera/upload)
- Expression overlays on faces
- Post-game summary
- 3D board view
- Sound effects

### Phase 2 — Growth (v1.1-v1.x)

- Family catalog creation: gallery upload or camera capture
- Auto-face-detect with manual crop fallback
- Family/piece naming
- Full Living Pieces: expression overlays + expanded phrases
- Post-game summary
- Sideline bench for captured pieces
- 3D board view
- Sound effects and capture/kinging animations
- Family rivalry stats
- Google Play Store distribution
- Privacy policy and COPPA compliance

### Phase 3 — Expansion (Future)

- Additional board games (chess, ludo) using same family-piece engine
- Online multiplayer: family vs family across devices
- Family catalog sharing
- Custom voice clips for piece reactions
- Leaderboards per family
- Themed board skins

### Risk Mitigation

| Risk | Mitigation |
|---|---|
| **Face extraction quality** | Pre-process at build time; manually fix failures in asset pipeline |
| **AI performance** | Test depth levels on mid-range device; ensure < 1s response |
| **APK size** | ML Kit adds ~10MB; acceptable for side-load, optimize for store |
| **Market validation** | Nephew plays for days unprompted = concept works |
| **Phase 2 signal** | Family members ask "can I put MY family in?" = validated |
| **Resource pressure** | Cut living pieces if needed — family faces alone are the core hook |

**Absolute minimum:** Checkers + DIAS faces + 2D board + AI + 2-player. Everything else can wait.

## Functional Requirements

### Onboarding & User Profile

- FR1: User can enter their name and age on first app launch
- FR2: System auto-selects difficulty level based on user's age
- FR3: System detects user's city via coarse location
- FR4: User can change name, age, and difficulty from settings
- FR5: User can switch app language between English and Portuguese (Portugal)

### Game Setup

- FR6: User can choose between single-player (vs AI) and two-player (pass-and-play) modes
- FR7: User can select a family catalog for white pieces and black pieces
- FR8: System randomly assigns family members to 12 piece positions per side
- FR9: System duplicates family members when a catalog has fewer than 12
- FR10: System randomly selects 12 when a catalog has more than 12

### Checkers Gameplay

- FR11: User can view a 2D board with family-face circular pieces
- FR12: User can select a piece and see highlighted valid moves
- FR13: User can move a piece by dragging to a valid square
- FR14: System enforces standard checkers rules (mandatory captures, multi-jump chains, kinging)
- FR15: System detects and enforces win/loss/draw conditions
- FR16: System promotes a piece to king on reaching the opponent's back row

### AI Opponent

- FR17: System plays as AI opponent with four difficulty levels (too easy, easy, medium, hard)
- FR18: User can change AI difficulty from settings at any time
- FR19: AI computes and executes moves without perceptible delay

### Living Pieces (MVP — Simple)

- FR20: System displays text speech bubbles on pieces when a capture occurs
- FR21: System displays text speech bubbles when a piece is kinged
- FR22: System selects contextually appropriate phrases from a bilingual phrase library

### Family Catalog

- FR23: System pre-loads "DIAS" family catalog with faces extracted from source images
- FR24: User can view family catalog members (face, name) before starting a game
- FR25: Each family catalog stores a family name, city, and member list (face image + display name)

### Game State & Session

- FR26: System saves game state when app is backgrounded or closed
- FR27: User can resume a saved game on app relaunch
- FR28: User can abandon a saved game and start fresh
- FR29: User can immediately start a new game after completing one

### Localization

- FR30: System displays all UI text, menus, and messages in the selected language
- FR31: System displays piece reaction phrases in the selected language
- FR32: User can switch language from settings with immediate effect

### App Information

- FR33: System displays app version, author ("Bruno Dias"), and last modification date
- FR34: User can view an about/info screen with app metadata

## Non-Functional Requirements

### Performance

- NFR1: App cold start to home screen in under 3 seconds on mid-range Android (3GB RAM, quad-core)
- NFR2: Game board interactive within 1 second of game start
- NFR3: Piece drag-and-drop latency under 50ms
- NFR4: AI move computation under 1 second on all difficulty levels
- NFR5: Speech bubbles appear/disappear within 1.5 seconds without blocking input
- NFR6: APK size under 50MB including bundled ML Kit model and DIAS assets
- NFR7: Memory usage under 200MB during gameplay

### Data Privacy

- NFR8: All user data stored exclusively on-device in app-internal storage
- NFR9: Zero network calls in v1.0
- NFR10: Location data stored locally only, never transmitted
- NFR11: App functions fully without internet connection

### Usability

- NFR12: All interactive elements minimum 48x48dp touch target
- NFR13: Body text minimum 16sp, readable at arm's length on 7" tablet
- NFR14: Color contrast ratio at least 4.5:1 for all text
- NFR15: All menu items include icons alongside text
- NFR16: Board and pieces render correctly on 5" to 10" screens
- NFR17: Portrait and landscape orientation supported (board auto-adjusts)

### Reliability

- NFR18: No crashes or data loss on backgrounding/foregrounding
- NFR19: Game state persists through process kills and device restarts
- NFR20: Core gameplay unaffected when optional permissions (camera, location) are denied

### Visual Appeal & Engagement

- NFR21: Visually attractive, appealing, and addictive — polished UI with vibrant colors, smooth animations, and a modern look that makes kids want to keep playing and adults want to show it off
