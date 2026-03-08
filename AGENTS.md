# MDD Checkers - Agent Guidelines

## Project Overview

Native Android checkers game with family-face pieces ("Living Pieces"). Kotlin + Jetpack Compose. 100% offline, no backend.

**Package:** `com.bdias.mddcheckers`
**Min SDK:** 26 (Android 8.0+)
**Author:** Bruno Dias

## Architecture

Single-module Android app with feature-based package structure:

```
app/src/main/java/com/bdias/mddcheckers/
  data/db/           # Room database, DAOs, entities
  data/repository/   # Repository layer (ViewModels access these, never DAOs directly)
  engine/            # Pure Kotlin game logic (ZERO Android imports)
  engine/model/      # Board, Piece, Move, GameResult data classes
  ui/theme/          # Material 3 theme (Color.kt, Type.kt, Theme.kt)
  ui/navigation/     # Type-safe @Serializable routes + NavGraph
  ui/home/           # Home screen
  ui/onboarding/     # First-time user setup
  ui/settings/       # Profile & preferences
  ui/catalog/        # Family catalog browser
  ui/game/setup/     # Game mode + family selection
  ui/game/board/     # Board rendering, game play, AI, speech bubbles
  ui/about/          # App metadata screen
```

## Build & Test Commands

```bash
./gradlew assembleDebug                    # Build debug APK
./gradlew testDebugUnitTest                # Unit tests (engine + repository)
adb install -r app/build/outputs/apk/debug/app-debug.apk  # Install
```

## Key Technology Choices

| Area | Choice | Notes |
|------|--------|-------|
| UI | Jetpack Compose + Material 3 | Custom vibrant family-game theme |
| State | ViewModel + StateFlow | Single `uiState: StateFlow<XUiState>` per screen |
| Navigation | Compose Navigation 2.8.x | Type-safe `@Serializable` route objects |
| Database | Room + KSP | Entities: UserProfile, FamilyCatalog, FamilyMember, GameSession |
| JSON | kotlinx.serialization | Never Gson or Moshi |
| AI | Minimax + alpha-beta pruning | Runs on `Dispatchers.Default` |
| Board | Canvas composable | `pointerInput` for drag-and-drop |
| i18n | strings.xml (en, pt-PT) | All user-visible text externalized |

## Coding Rules (MUST follow)

### Naming
- Packages: `com.bdias.mddcheckers.{feature}` (all lowercase)
- Classes: PascalCase (`GameViewModel`, `CheckersEngine`)
- Functions: camelCase (`getValidMoves()`)
- Constants: UPPER_SNAKE_CASE (`BOARD_SIZE = 8`)
- Composables: PascalCase (`BoardCanvas`, `SpeechBubble`)
- ViewModels: `{Feature}ViewModel`
- UI State: `{Feature}UiState` data class
- Screens: `{Feature}Screen`

### State Management Pattern
```kotlin
// Every ViewModel exposes:
val uiState: StateFlow<FeatureUiState>   // immutable data class
// One-shot events via:
val events: SharedFlow<FeatureEvent>
// UI collects with:
collectAsStateWithLifecycle()
```

### Anti-Patterns (NEVER do these)
- Game logic in ViewModel or Composable (keep in `engine/`)
- `mutableStateOf` in ViewModel (use `MutableStateFlow`)
- Android imports in `engine/` package
- Hardcoded user-visible strings (use `strings.xml`)
- `GlobalScope` for coroutines
- Image BLOBs in Room (store file paths)
- Gson or Moshi (use kotlinx.serialization)
- LiveData (use StateFlow)

### Difficulty Enum (use exactly)
```kotlin
enum class Difficulty(val depth: Int) {
    TOO_EASY(2), EASY(3), MEDIUM(5), HARD(8)
}
```

## Current Status & Roadmap

### DONE
- [x] Story 1.1: Android project scaffolded, navigation shell, HomeScreen, AboutScreen, Material 3 theme, EN+PT strings

### TODO (in priority order)

**Epic 1: Foundation (remaining)**
- [ ] Story 1.2: Language switching from Settings with immediate effect
- [ ] Story 1.3: About screen polish (already functional, may need icon/launcher)

**Epic 2: Onboarding & Profile**
- [ ] Story 2.1: First-time onboarding (name, age, auto-difficulty, Room persist)
- [ ] Story 2.2: City detection via ACCESS_COARSE_LOCATION (graceful denial)
- [ ] Story 2.3: Settings screen (edit profile, change difficulty, language)

**Epic 3: Family Catalog**
- [ ] Story 3.1: Room entities (UserProfile, FamilyCatalog, FamilyMember) + pre-populated DIAS catalog
- [ ] Story 3.2: Catalog browse screen (grid of face + name)

**Epic 4: Game Setup**
- [ ] Story 4.1: Game mode selection (vs AI / 2 Players)
- [ ] Story 4.2: Family selection + random piece assignment (handle <12 and >12 members)

**Epic 5: Gameplay**
- [ ] Story 5.1: Canvas board rendering with family-face circular pieces
- [ ] Story 5.2: Piece selection + valid move highlighting
- [ ] Story 5.3: Drag-to-move + turn management (<50ms latency)
- [ ] Story 5.4: Checkers rules engine (pure Kotlin, mandatory captures, multi-jump, kinging)
- [ ] Story 5.5: Win/loss/draw detection + Play Again

**Epic 6: AI**
- [ ] Story 6.1: Minimax AI with alpha-beta pruning, 4 difficulty levels, background thread

**Epic 7: Living Pieces**
- [ ] Story 7.1: Speech bubble reactions on capture/kinging (bilingual, 3-5 phrases, 1-1.5s display)

**Epic 8: Session Management**
- [ ] Story 8.1: Auto-save on background/close, resume on relaunch
- [ ] Story 8.2: Abandon game + new game flow

## Reference Documents

- PRD: `_bmad-output/planning-artifacts/prd.md`
- Architecture: `_bmad-output/planning-artifacts/architecture.md`
- Epics & Stories: `_bmad-output/planning-artifacts/epics.md`
- Source family photos (NOT in APK): `imgs/`

## Security & Privacy

- No internet permission in manifest — zero network calls
- All data on-device in app-internal storage
- Location data stored locally only, never transmitted
- This is a private family-photo project — do not add personal photos without explicit approval
