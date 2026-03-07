---
stepsCompleted: ['step-01-init', 'step-02-context', 'step-03-starter', 'step-04-decisions', 'step-05-patterns', 'step-06-structure', 'step-07-validation', 'step-08-complete']
inputDocuments: ['prd.md', 'epics.md']
workflowType: 'architecture'
project_name: 'MDD_Checkers'
user_name: 'BD'
date: '2026-03-07'
lastStep: 8
status: 'complete'
completedAt: '2026-03-07'
---

# Architecture Decision Document

_This document builds collaboratively through step-by-step discovery. Sections are appended as we work through each architectural decision together._

## Project Context Analysis

### Requirements Overview

**Functional Requirements:**
34 FRs across 8 categories: Onboarding (FR1-5), Game Setup (FR6-10), Gameplay (FR11-16), AI (FR17-19), Living Pieces (FR20-22), Family Catalog (FR23-25), Session Management (FR26-29), Localization & Metadata (FR30-34). The core architectural challenge is the game engine — checkers rules enforcement, AI computation, and board state management — wrapped in a family-personalization layer that makes static pieces feel alive.

**Non-Functional Requirements:**
Performance-critical: <3s cold start (NFR1), <1s board interactive (NFR2), <50ms drag latency (NFR3), <1s AI move (NFR4). Privacy-strict: zero network calls (NFR9), all data on-device (NFR8). Usability-demanding: 48dp touch targets (NFR12), 5"-10" screen range (NFR16), portrait+landscape (NFR17). Visual polish is a core NFR (NFR21) — not optional.

**Scale & Complexity:**

- Primary domain: Native Android (Kotlin + Jetpack Compose)
- Complexity level: Low-Medium
- Estimated architectural components: ~8 (Navigation, Onboarding, Settings, Catalog, Game Setup, Game Engine/Board, AI Engine, Session Manager)

### Technical Constraints & Dependencies

- Kotlin + Jetpack Compose (mandated by PRD)
- Android 8.0+ (API 26+), min 3GB RAM quad-core
- Room database for structured data, SharedPreferences for user prefs
- Google ML Kit Face Detection — bundled model, build-time only for v1.0
- No internet permission in APK
- APK < 50MB including ML Kit model + DIAS face assets
- Standard English/international draughts ruleset (8x8, 12 per side)

### Cross-Cutting Concerns Identified

- **Localization (i18n):** Every user-visible string externalized to strings.xml (en, pt-PT). Includes game phrases (Living Pieces). Immediate switch without restart.
- **Game State Model:** Central to gameplay, AI, session persistence, and living pieces. Must be serializable for Room storage and survive process death.
- **Family Catalog Data:** Shared across catalog browse, game setup, board rendering. Images in internal storage, metadata in Room.
- **Screen Adaptation:** Board rendering must scale 5"-10", portrait+landscape. All touch targets 48dp minimum.
- **Difficulty Configuration:** Flows from onboarding (age-based auto-select) through settings into AI search depth. Must be consistent across all access points.
- **Lifecycle Management:** Game state auto-saved on background/close, restored on relaunch. No data loss through process kills or restarts.

## Starter Template Evaluation

### Primary Technology Domain

Native Android (Kotlin + Jetpack Compose) — mandated by PRD. No framework choice needed.

### Starter Options Considered

| Option | Pros | Cons | Verdict |
|--------|------|------|---------|
| Android Studio Empty Compose Activity | Clean, minimal, AGP 9.0 built-in Kotlin | Needs manual dependency additions | Selected |
| Now in Android (NIA) | Production patterns, multi-module | Overkill for solo dev, family game scope | Rejected |
| Manual Gradle | Full control | No benefit over wizard for this project | Rejected |

### Selected Starter: Android Studio Empty Compose Activity (AGP 9.0)

**Rationale:** Cleanest starting point for a solo-dev Compose project. AGP 9.0 includes Kotlin support built-in (no separate Kotlin plugin needed). We add project-specific dependencies on top.

**Initialization Command:**

```bash
# Create via Android Studio > New Project > Empty Compose Activity
# Project name: MDD_Checkers
# Package: com.bdias.mddcheckers
# Min SDK: API 26 (Android 8.0)
# Build configuration language: Kotlin DSL
```

**Architectural Decisions Provided by Starter:**

**Language & Runtime:**
- Kotlin (built into AGP 9.0, no separate plugin)
- Kotlin 2.1.x (latest stable with AGP 9.0)
- KSP for annotation processing (Room compiler)

**UI Framework:**
- Jetpack Compose BOM 2026.02.01
- Material 3 (1.4.x via BOM)
- Compose Navigation 2.9.x with type-safe routes (@Serializable)

**Styling Solution:**
- Material 3 theming (dynamic color support)
- Custom theme with vibrant family-game palette (NFR21)

**Build Tooling:**
- AGP 9.0 with Kotlin DSL (build.gradle.kts)
- Version catalog (libs.versions.toml)

**Key Dependencies to Add:**

| Dependency | Version | Purpose |
|------------|---------|---------|
| Compose BOM | 2026.02.01 | UI framework alignment |
| Navigation Compose | 2.9.x | Type-safe screen navigation |
| Room + KSP | 2.8.4 | Local database (profiles, catalogs, game state) |
| ML Kit Face Detection (bundled) | 16.1.7 | DIAS face extraction (build-time tool) |
| DataStore/SharedPreferences | latest | Language, difficulty prefs |
| Lifecycle ViewModel Compose | latest | Screen state management |

**Testing Framework:**
- JUnit 5 for unit tests (game engine, AI)
- Compose UI testing for board interactions
- No integration/E2E framework needed for v1.0

**Code Organization:**
- Single module (no multi-module — unnecessary for this scope)
- Feature-based package structure under com.bdias.mddcheckers

**Note:** Project initialization using Android Studio wizard should be the first implementation story.

## Core Architectural Decisions

### Decision Priority Analysis

**Critical Decisions (Block Implementation):**
- Data model: Room entities with relationships + JSON for game state
- UI rendering: Canvas-based board with pointerInput drag-and-drop
- State management: ViewModel + StateFlow per screen
- Image storage: PNG files in internal storage, Room stores paths

**Important Decisions (Shape Architecture):**
- Single module, feature-based package structure
- Game engine as pure Kotlin (no Android dependencies) for testability
- AI runs on Dispatchers.Default coroutine (background thread)

**Deferred Decisions (Post-MVP):**
- CI/CD pipeline (v1.1 Play Store)
- Authentication/encryption (if needed for catalog sharing)
- Multi-module migration (if codebase grows)

### Data Architecture

| Decision | Choice | Rationale |
|----------|--------|-----------|
| Database | Room 2.8.4 + KSP | PRD mandated, mature, Kotlin-first |
| Schema approach | Entities with @Relation | Small model, clear relationships (catalog->members) |
| Game state persistence | JSON column in Room | Board is atomic unit, never query individual pieces |
| User preferences | SharedPreferences | Language, difficulty — simple key-value, fast reads |
| Image storage | PNG in filesDir, paths in Room | Standard practice, keeps DB lean |
| Pre-populated data | Room .createFromAsset() for DIAS catalog | Bundled DB with pre-extracted face references |

**Room Entities:**
- `UserProfile` (id, name, age, city, difficulty, createdAt)
- `FamilyCatalog` (id, familyName, city)
- `FamilyMember` (id, catalogId, displayName, faceImagePath)
- `GameSession` (id, boardStateJson, currentTurn, gameMode, whiteCatalogId, blackCatalogId, status, savedAt)

### Authentication & Security

Not applicable for v1.0. No auth, no API, no encryption. All data app-internal. Revisit for v1.1+ if Play Store or catalog sharing is added.

### API & Communication Patterns

Not applicable. No backend. Internal communication via ViewModel StateFlow to Compose UI. Game engine exposed as pure Kotlin functions called from ViewModel.

### Frontend Architecture

| Decision | Choice | Rationale |
|----------|--------|-----------|
| State management | ViewModel + StateFlow | De facto Compose pattern, lifecycle-aware |
| Board rendering | Canvas composable | Full control for drag, animation, speech bubbles; <50ms latency |
| Drag-and-drop | pointerInput + detectDragGestures | Native Compose, snap-to-grid on release, animate snap-back |
| Navigation | Compose Navigation 2.9.x, type-safe @Serializable routes | Modern, compile-time safe |
| Theming | Material 3 custom theme | Vibrant family-game palette (NFR21) |
| Orientation | Both portrait + landscape, board auto-scales | Canvas-based rendering adapts naturally |
| Speech bubbles | Overlay composable positioned relative to piece on Canvas | Non-blocking, timed dismiss (1-1.5s) |

**Screen ViewModel Mapping:**
- `HomeViewModel` — minimal, navigation only
- `OnboardingViewModel` — profile creation, age->difficulty mapping
- `SettingsViewModel` — profile editing, language switch
- `CatalogViewModel` — family browse, member grid
- `GameSetupViewModel` — mode selection, family picking, piece assignment
- `GameViewModel` — board state, rules engine, AI integration, living pieces

### Infrastructure & Deployment

| Decision | Choice | Rationale |
|----------|--------|-----------|
| Build system | AGP 9.0, Kotlin DSL, version catalog | Current standard |
| Signing | Debug for dev, release keystore for side-load | Minimal viable |
| Versioning | versionCode + versionName in build.gradle.kts | Author + date via BuildConfig |
| CI/CD | None for v1.0 | Solo dev, side-loaded APK |
| Monitoring | None for v1.0 | Offline app, no telemetry |

### Decision Impact Analysis

**Implementation Sequence:**
1. Project setup + navigation shell (Story 1.1)
2. Room database + entities + pre-populated DIAS catalog (Story 3.1)
3. Onboarding flow writing to Room (Story 2.1)
4. Game engine (pure Kotlin, no UI) — rules, validation, state (Story 5.4)
5. Canvas board rendering + drag-and-drop (Stories 5.1-5.3)
6. AI engine on background coroutine (Story 6.1)
7. Living pieces overlay (Story 7.1)
8. Game session save/resume (Story 8.1)

**Cross-Component Dependencies:**
- Game engine (pure Kotlin) is dependency-free — testable in isolation
- GameViewModel depends on: game engine, AI engine, Room (game session), catalog data
- Board Canvas depends on: GameViewModel state, family member images
- Living pieces depend on: game engine events (capture, kinging), localization

## Implementation Patterns & Consistency Rules

### Pattern Categories Defined

**Critical Conflict Points Identified:** 12 areas where AI agents could make different choices

### Naming Patterns

**Database Naming Conventions:**
- Table names: PascalCase matching entity class (`UserProfile`, `FamilyCatalog`, `FamilyMember`, `GameSession`)
- Column names: camelCase (`displayName`, `faceImagePath`, `familyName`)
- Foreign keys: `{referenced_table}Id` in camelCase (`catalogId`, `whiteCatalogId`)
- Room annotations match Kotlin property names — no `@ColumnInfo` rename unless needed

**Code Naming Conventions:**
- Packages: `com.bdias.mddcheckers.{feature}` — all lowercase
- Classes: PascalCase (`GameViewModel`, `CheckersEngine`, `HomeScreen`)
- Functions: camelCase (`getValidMoves()`, `executeCapture()`, `loadCatalog()`)
- Constants: UPPER_SNAKE_CASE (`MAX_PIECES = 12`, `BOARD_SIZE = 8`)
- Composables: PascalCase function name (`BoardCanvas`, `SpeechBubble`, `PieceView`)
- ViewModels: `{Feature}ViewModel` (`GameViewModel`, `SettingsViewModel`)
- UI State: `{Feature}UiState` data class (`GameUiState`, `OnboardingUiState`)
- Screen composables: `{Feature}Screen` (`HomeScreen`, `GameScreen`, `SettingsScreen`)

**File Naming Conventions:**
- Kotlin files: match primary class name (`GameViewModel.kt`, `CheckersEngine.kt`)
- Composable files: match screen/component name (`HomeScreen.kt`, `BoardCanvas.kt`)
- Entity files: match entity name (`UserProfile.kt`, `FamilyCatalog.kt`)
- String resources: `strings.xml` (en), `strings.xml` in `values-pt-rPT/` (Portuguese)

### Structure Patterns

**Project Organization — Feature-Based:**
```
com.bdias.mddcheckers/
  data/
    db/                    # Room database, DAOs, entities
      MddDatabase.kt
      UserProfileDao.kt
      FamilyCatalogDao.kt
      GameSessionDao.kt
      entity/
        UserProfile.kt
        FamilyCatalog.kt
        FamilyMember.kt
        GameSession.kt
    repository/            # Repository layer (single source of truth)
      UserRepository.kt
      CatalogRepository.kt
      GameRepository.kt
  engine/                  # Pure Kotlin game logic (no Android deps)
    CheckersEngine.kt      # Rules, validation, state transitions
    AiEngine.kt            # Minimax with alpha-beta pruning
    model/
      Board.kt             # Board state representation
      Piece.kt             # Piece data (position, isKing, side)
      Move.kt              # Move representation (from, to, captures)
      GameResult.kt        # Win/loss/draw
  ui/
    theme/                 # Material 3 theme
      Theme.kt
      Color.kt
      Type.kt
    home/
      HomeScreen.kt
      HomeViewModel.kt
    onboarding/
      OnboardingScreen.kt
      OnboardingViewModel.kt
    settings/
      SettingsScreen.kt
      SettingsViewModel.kt
    catalog/
      CatalogScreen.kt
      CatalogViewModel.kt
    game/
      setup/
        GameSetupScreen.kt
        GameSetupViewModel.kt
      board/
        GameScreen.kt
        GameViewModel.kt
        BoardCanvas.kt      # Canvas-based board rendering
        PieceRenderer.kt    # Face image drawing on pieces
        SpeechBubble.kt     # Living pieces overlay
    about/
      AboutScreen.kt
    navigation/
      NavGraph.kt           # Type-safe routes
      Routes.kt             # @Serializable route definitions
  MddCheckersApp.kt         # Application class
  MainActivity.kt
```

**Test Organization — Mirrors Source:**
```
test/                        # Unit tests
  engine/
    CheckersEngineTest.kt
    AiEngineTest.kt
  data/repository/
    UserRepositoryTest.kt
androidTest/                 # Instrumented tests (only if needed)
  ui/game/
    BoardCanvasTest.kt
```

### Format Patterns

**Game State JSON Format (for Room storage):**
```json
{
  "board": [[0,1,0,1,...], ...],
  "pieces": [
    {"row": 0, "col": 1, "side": "WHITE", "isKing": false, "memberId": 3}
  ],
  "currentTurn": "WHITE",
  "moveHistory": []
}
```
- Side values: `"WHITE"`, `"BLACK"` (uppercase enum names)
- Use Kotlin serialization (`kotlinx.serialization`) for JSON — not Gson, not Moshi

**Difficulty Enum:**
```kotlin
enum class Difficulty(val depth: Int) {
    TOO_EASY(2), EASY(3), MEDIUM(5), HARD(8)
}
```

### Communication Patterns

**State Management — ViewModel to UI:**
- Every ViewModel exposes a single `val uiState: StateFlow<{Feature}UiState>`
- UI state is an immutable data class — never mutate, always copy
- One-shot events (navigation, snackbar) via `SharedFlow<{Feature}Event>`
- UI collects state with `collectAsStateWithLifecycle()`

**Example Pattern:**
```kotlin
// State
data class GameUiState(
    val board: Board = Board(),
    val selectedPiece: Position? = null,
    val validMoves: List<Move> = emptyList(),
    val activeBubble: SpeechBubble? = null,
    val gameResult: GameResult? = null,
    val isAiThinking: Boolean = false
)

// ViewModel exposes
val uiState: StateFlow<GameUiState>
fun onPieceSelected(position: Position)
fun onMoveMade(move: Move)
```

**Game Engine to ViewModel:**
- Engine functions are pure: `fun getValidMoves(board: Board, position: Position): List<Move>`
- Engine never holds state — ViewModel owns state, engine computes
- AI engine returns via `suspend fun computeMove(board: Board, difficulty: Difficulty): Move`

### Process Patterns

**Error Handling:**
- Game engine: throw `IllegalMoveException` for rule violations (caught by ViewModel)
- UI layer: never crashes — catch and display user-friendly message
- Repository layer: return `Result<T>` for database operations
- No global error handler needed (offline app, no network errors)

**Loading States:**
- `isLoading: Boolean` field in UiState data classes
- AI thinking: `isAiThinking: Boolean` in `GameUiState` — shows indicator, blocks input
- No skeleton screens needed (all data is local, loads instantly)

**Lifecycle Handling:**
- Game auto-saves in `GameViewModel.onCleared()` and `Lifecycle.ON_STOP`
- Never save in `onPause` (too frequent on multi-window)
- Restore check on `GameViewModel.init {}` — load last session from Room

### Enforcement Guidelines

**All AI Agents MUST:**
- Use the package structure above — no alternative layouts
- Follow the ViewModel + StateFlow pattern — no LiveData, no mutableStateOf at ViewModel level
- Keep game engine in `engine/` package with zero Android imports
- Use `kotlinx.serialization` for all JSON — never Gson/Moshi
- Externalize ALL user-visible strings to `strings.xml` — zero hardcoded text
- Use the Difficulty enum exactly as defined — same depth values
- Name files matching their primary class

**Anti-Patterns (NEVER do these):**
- Putting game logic in ViewModel or Composable
- Using `mutableStateOf` in ViewModel (use `MutableStateFlow` instead)
- Importing `android.*` in `engine/` package
- Hardcoding any user-visible string
- Using `GlobalScope` for coroutines
- Storing images as BLOBs in Room

## Project Structure & Boundaries

### Complete Project Directory Structure

```
MDD_Checkers/
├── .gitignore
├── build.gradle.kts                  # Root build file
├── settings.gradle.kts               # Module settings
├── gradle.properties
├── gradle/
│   ├── wrapper/
│   │   ├── gradle-wrapper.jar
│   │   └── gradle-wrapper.properties
│   └── libs.versions.toml            # Version catalog
├── app/
│   ├── build.gradle.kts              # App module build (deps, signing, KSP)
│   ├── proguard-rules.pro
│   ├── src/
│   │   ├── main/
│   │   │   ├── AndroidManifest.xml
│   │   │   ├── java/com/bdias/mddcheckers/
│   │   │   │   ├── MddCheckersApp.kt
│   │   │   │   ├── MainActivity.kt
│   │   │   │   ├── data/
│   │   │   │   │   ├── db/
│   │   │   │   │   │   ├── MddDatabase.kt
│   │   │   │   │   │   ├── UserProfileDao.kt
│   │   │   │   │   │   ├── FamilyCatalogDao.kt
│   │   │   │   │   │   ├── GameSessionDao.kt
│   │   │   │   │   │   └── entity/
│   │   │   │   │   │       ├── UserProfile.kt
│   │   │   │   │   │       ├── FamilyCatalog.kt
│   │   │   │   │   │       ├── FamilyMember.kt
│   │   │   │   │   │       └── GameSession.kt
│   │   │   │   │   └── repository/
│   │   │   │   │       ├── UserRepository.kt
│   │   │   │   │       ├── CatalogRepository.kt
│   │   │   │   │       └── GameRepository.kt
│   │   │   │   ├── engine/
│   │   │   │   │   ├── CheckersEngine.kt
│   │   │   │   │   ├── AiEngine.kt
│   │   │   │   │   └── model/
│   │   │   │   │       ├── Board.kt
│   │   │   │   │       ├── Piece.kt
│   │   │   │   │       ├── Move.kt
│   │   │   │   │       └── GameResult.kt
│   │   │   │   └── ui/
│   │   │   │       ├── theme/
│   │   │   │       │   ├── Theme.kt
│   │   │   │       │   ├── Color.kt
│   │   │   │       │   └── Type.kt
│   │   │   │       ├── navigation/
│   │   │   │       │   ├── NavGraph.kt
│   │   │   │       │   └── Routes.kt
│   │   │   │       ├── home/
│   │   │   │       │   └── HomeScreen.kt
│   │   │   │       ├── onboarding/
│   │   │   │       │   ├── OnboardingScreen.kt
│   │   │   │       │   └── OnboardingViewModel.kt
│   │   │   │       ├── settings/
│   │   │   │       │   ├── SettingsScreen.kt
│   │   │   │       │   └── SettingsViewModel.kt
│   │   │   │       ├── catalog/
│   │   │   │       │   ├── CatalogScreen.kt
│   │   │   │       │   └── CatalogViewModel.kt
│   │   │   │       ├── game/
│   │   │   │       │   ├── setup/
│   │   │   │       │   │   ├── GameSetupScreen.kt
│   │   │   │       │   │   └── GameSetupViewModel.kt
│   │   │   │       │   └── board/
│   │   │   │       │       ├── GameScreen.kt
│   │   │   │       │       ├── GameViewModel.kt
│   │   │   │       │       ├── BoardCanvas.kt
│   │   │   │       │       ├── PieceRenderer.kt
│   │   │   │       │       └── SpeechBubble.kt
│   │   │   │       └── about/
│   │   │   │           └── AboutScreen.kt
│   │   │   ├── res/
│   │   │   │   ├── values/
│   │   │   │   │   ├── strings.xml          # English (default)
│   │   │   │   │   ├── colors.xml
│   │   │   │   │   └── themes.xml
│   │   │   │   ├── values-pt-rPT/
│   │   │   │   │   └── strings.xml          # Portuguese (Portugal)
│   │   │   │   ├── drawable/
│   │   │   │   │   ├── ic_launcher_foreground.xml
│   │   │   │   │   └── ic_play.xml          # Menu icons
│   │   │   │   ├── mipmap-*/                # App launcher icons
│   │   │   │   └── font/                    # Custom fonts (if needed)
│   │   │   └── assets/
│   │   │       ├── databases/
│   │   │       │   └── mdd_checkers.db      # Pre-populated Room DB (DIAS catalog)
│   │   │       └── faces/
│   │   │           └── dias/                # Pre-extracted DIAS face crops
│   │   │               ├── miguel.png
│   │   │               ├── bruno.png
│   │   │               └── manifest.json    # Face->member mapping
│   │   ├── test/java/com/bdias/mddcheckers/
│   │   │   ├── engine/
│   │   │   │   ├── CheckersEngineTest.kt
│   │   │   │   ├── AiEngineTest.kt
│   │   │   │   └── model/
│   │   │   │       ├── BoardTest.kt
│   │   │   │       └── MoveTest.kt
│   │   │   └── data/repository/
│   │   │       └── GameRepositoryTest.kt
│   │   └── androidTest/java/com/bdias/mddcheckers/
│   │       └── ui/game/
│   │           └── BoardCanvasTest.kt
├── imgs/                              # Source family photos (NOT in APK)
│   ├── Miguel.jpg
│   ├── Bruno + Miguel.jpg
│   └── ...                            # 32 source images
└── tools/
    └── face_extractor.py              # Build-time ML Kit face extraction script
```

### Architectural Boundaries

**Component Boundaries:**

| Boundary | Rule | Communication |
|----------|------|---------------|
| `engine/` <-> `ui/` | Engine has ZERO Android imports | ViewModel calls engine functions, passes results to UI via StateFlow |
| `data/` <-> `ui/` | UI never accesses DAOs directly | Repository pattern — ViewModels call repositories |
| `data/` <-> `engine/` | Engine never accesses database | ViewModel bridges: loads from repo, feeds to engine |
| `ui/game/board/` <-> `ui/game/setup/` | Separate concerns | Setup produces config, board consumes it via navigation args |

**Data Boundaries:**

| Layer | Access Pattern |
|-------|---------------|
| Room DAOs | Only accessed by Repository classes |
| Repositories | Accessed by ViewModels only |
| SharedPreferences | Accessed via a single `PreferencesManager` utility |
| Face images (filesDir) | Read by `PieceRenderer` via file path from Room |

**Data Flow:**
```
User Input -> Composable -> ViewModel -> Engine (compute) -> ViewModel (update state) -> StateFlow -> Composable (recompose)
                                      -> Repository (persist) -> Room DB
```

### Requirements to Structure Mapping

**Epic -> Directory Mapping:**

| Epic | Primary Directories | Key Files |
|------|--------------------|-----------|
| Epic 1: App Shell | `ui/home/`, `ui/navigation/`, `ui/about/`, `ui/theme/`, `res/values/` | NavGraph.kt, Routes.kt, HomeScreen.kt, AboutScreen.kt, strings.xml |
| Epic 2: Onboarding | `ui/onboarding/`, `ui/settings/`, `data/db/entity/`, `data/repository/` | OnboardingScreen.kt, SettingsScreen.kt, UserProfile.kt, UserRepository.kt |
| Epic 3: Family Catalog | `ui/catalog/`, `data/db/entity/`, `data/repository/`, `assets/faces/` | CatalogScreen.kt, FamilyCatalog.kt, FamilyMember.kt, CatalogRepository.kt |
| Epic 4: Game Setup | `ui/game/setup/` | GameSetupScreen.kt, GameSetupViewModel.kt |
| Epic 5: Gameplay | `ui/game/board/`, `engine/`, `engine/model/` | BoardCanvas.kt, GameViewModel.kt, CheckersEngine.kt, Board.kt, Move.kt |
| Epic 6: AI | `engine/` | AiEngine.kt |
| Epic 7: Living Pieces | `ui/game/board/`, `res/values/` | SpeechBubble.kt, strings.xml (phrase entries) |
| Epic 8: Session Mgmt | `data/db/`, `data/repository/`, `ui/game/board/` | GameSession.kt, GameSessionDao.kt, GameRepository.kt, GameViewModel.kt |

**Cross-Cutting Concerns -> Locations:**

| Concern | Files |
|---------|-------|
| Localization | `res/values/strings.xml`, `res/values-pt-rPT/strings.xml` |
| Theming | `ui/theme/Theme.kt`, `ui/theme/Color.kt`, `ui/theme/Type.kt` |
| Navigation | `ui/navigation/NavGraph.kt`, `ui/navigation/Routes.kt` |
| Difficulty | `engine/model/` (enum), `data/db/entity/UserProfile.kt`, `ui/settings/` |
| Game state persistence | `data/db/GameSessionDao.kt`, `data/repository/GameRepository.kt` |

### Asset Organization

**Pre-extracted faces (`assets/faces/dias/`):**
- One circular PNG crop per DIAS family member (~50-100KB each)
- `manifest.json` maps filename to display name and member ID
- Generated at build time by `tools/face_extractor.py` from `imgs/` source photos
- Copied to app internal storage on first launch, paths stored in Room

**Source photos (`imgs/`):**
- NOT included in APK — used only by face extraction tool
- 32 DIAS family photos for ML Kit processing

### Development Workflow

**Build:** `./gradlew assembleDebug` -> APK in `app/build/outputs/apk/debug/`
**Test:** `./gradlew testDebugUnitTest` (engine + repository tests)
**Install:** `adb install -r app/build/outputs/apk/debug/app-debug.apk`
**Face extraction:** `python tools/face_extractor.py --input imgs/ --output app/src/main/assets/faces/dias/`

## Architecture Validation Results

### Coherence Validation

**Decision Compatibility:**
All technology choices are compatible: AGP 9.0 + Kotlin 2.1.x + Compose BOM 2026.02.01 + Room 2.8.4 KSP + Navigation 2.9.x + kotlinx.serialization. No version conflicts. ML Kit 16.1.7 bundled model is a build-time tool only, no runtime dependency conflict.

**Pattern Consistency:**
- Naming conventions follow standard Kotlin/Android patterns throughout
- ViewModel + StateFlow pattern is consistent across all 6 screens
- Repository pattern uniformly mediates all data access
- Engine isolation (zero Android imports) is clearly bounded

**Structure Alignment:**
- Feature-based package structure maps cleanly to epics
- Boundary rules (engine/data/ui) are enforceable by import checks
- Test organization mirrors source for discoverability

### Requirements Coverage Validation

**Epic Coverage:**

| Epic | Architectural Support | Status |
|------|----------------------|--------|
| Epic 1: App Shell | Navigation, theme, i18n, about screen — all mapped | Covered |
| Epic 2: Onboarding | UserProfile entity, UserRepository, OnboardingViewModel | Covered |
| Epic 3: Family Catalog | FamilyCatalog/FamilyMember entities, CatalogRepository, assets pipeline | Covered |
| Epic 4: Game Setup | GameSetupViewModel, piece assignment logic, navigation args | Covered |
| Epic 5: Gameplay | CheckersEngine (pure Kotlin), BoardCanvas, GameViewModel, drag-and-drop | Covered |
| Epic 6: AI | AiEngine (minimax), Dispatchers.Default, Difficulty enum with depth mapping | Covered |
| Epic 7: Living Pieces | SpeechBubble composable, bilingual phrases in strings.xml, timed overlay | Covered |
| Epic 8: Session Mgmt | GameSession entity, GameRepository, lifecycle save/restore pattern | Covered |

**NFR Coverage:**

| NFR | Architectural Support |
|-----|----------------------|
| NFR1 (<3s cold start) | Minimal startup, pre-populated DB, no network |
| NFR2 (<1s board interactive) | Canvas renders immediately from in-memory state |
| NFR3 (<50ms drag) | pointerInput on Canvas, no recomposition overhead |
| NFR4 (<1s AI) | Background coroutine, depth-limited minimax |
| NFR5 (speech bubbles 1.5s) | Overlay composable, timed dismiss, non-blocking |
| NFR6 (<50MB APK) | ML Kit bundled ~7MB + face PNGs ~2MB + app ~5MB = ~14MB |
| NFR7 (<200MB memory) | Face images loaded on demand, board state is lightweight |
| NFR8-11 (privacy/offline) | No internet permission, all data in app sandbox |
| NFR12-15 (usability) | Material 3 theme, 48dp targets, 16sp text in theme |
| NFR16-17 (screen/orientation) | Canvas auto-scales, both orientations supported |
| NFR18-19 (reliability) | Room persistence, lifecycle-aware save in ON_STOP + onCleared |
| NFR20 (permissions) | Location optional with fallback, no camera in v1.0 |
| NFR21 (visual polish) | Custom Material 3 theme, vibrant palette, smooth Canvas animations |

### Implementation Readiness Validation

**Decision Completeness:** All critical decisions documented with specific versions. No ambiguous choices.

**Structure Completeness:** Every file mapped to an epic. Full directory tree with Android-specific paths (res, assets, manifest).

**Pattern Completeness:** Naming, state management, error handling, lifecycle, and JSON serialization patterns all specified with examples and anti-patterns.

### Gap Analysis Results

**No critical gaps found.**

**Minor gaps (non-blocking):**
1. **PreferencesManager utility** — mentioned in data boundaries but not in project structure. Should be `data/PreferencesManager.kt`. Trivial to add during Story 1.1.
2. **Dependency injection** — not using Hilt/Koin. ViewModels will manually instantiate repositories. Acceptable for this scope — add DI in v1.1 if needed.
3. **Face extractor tool** — `tools/face_extractor.py` referenced but not yet implemented. Needed before Epic 3 but can use manually cropped placeholders initially.

### Architecture Completeness Checklist

**Requirements Analysis**
- [x] Project context thoroughly analyzed
- [x] Scale and complexity assessed
- [x] Technical constraints identified
- [x] Cross-cutting concerns mapped

**Architectural Decisions**
- [x] Critical decisions documented with versions
- [x] Technology stack fully specified
- [x] Integration patterns defined
- [x] Performance considerations addressed

**Implementation Patterns**
- [x] Naming conventions established
- [x] Structure patterns defined
- [x] Communication patterns specified
- [x] Process patterns documented

**Project Structure**
- [x] Complete directory structure defined
- [x] Component boundaries established
- [x] Integration points mapped
- [x] Requirements to structure mapping complete

### Architecture Readiness Assessment

**Overall Status:** READY FOR IMPLEMENTATION

**Confidence Level:** High

**Key Strengths:**
- Pure Kotlin game engine enables isolated unit testing
- Canvas-based board gives full rendering control for performance NFRs
- Pre-populated Room DB eliminates first-launch complexity
- Single module keeps build simple for solo developer
- Clear boundary rules prevent cross-layer contamination

**Areas for Future Enhancement:**
- Dependency injection (Hilt) if codebase grows
- Multi-module split if compile times increase
- CI/CD pipeline for Play Store distribution
- Automated face extraction pipeline

### Implementation Handoff

**AI Agent Guidelines:**
- Follow all architectural decisions exactly as documented
- Use implementation patterns consistently across all components
- Respect project structure and boundaries
- Refer to this document for all architectural questions

**First Implementation Priority:**
1. Create Android project via Android Studio (Empty Compose Activity, AGP 9.0)
2. Configure build.gradle.kts with all dependencies from version catalog
3. Set up package structure matching the defined tree
4. Implement navigation shell with placeholder screens
