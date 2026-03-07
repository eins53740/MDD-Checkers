---
stepsCompleted: ['step-01-validate-prerequisites', 'step-02-design-epics', 'step-03-create-stories']
inputDocuments: ['prd.md']
---

# MDD_Checkers - Epic Breakdown

## Overview

This document provides the complete epic and story breakdown for MDD_Checkers, decomposing the requirements from the PRD into implementable stories. 8 epics, 17 stories covering all 34 FRs and 21 NFRs.

## Requirements Inventory

### Functional Requirements

- FR1: User can enter their name and age on first app launch
- FR2: System auto-selects difficulty level based on user's age
- FR3: System detects user's city via coarse location
- FR4: User can change name, age, and difficulty from settings
- FR5: User can switch app language between English and Portuguese (Portugal)
- FR6: User can choose between single-player (vs AI) and two-player (pass-and-play) modes
- FR7: User can select a family catalog for white pieces and black pieces
- FR8: System randomly assigns family members to 12 piece positions per side
- FR9: System duplicates family members when a catalog has fewer than 12
- FR10: System randomly selects 12 when a catalog has more than 12
- FR11: User can view a 2D board with family-face circular pieces
- FR12: User can select a piece and see highlighted valid moves
- FR13: User can move a piece by dragging to a valid square
- FR14: System enforces standard checkers rules (mandatory captures, multi-jump chains, kinging)
- FR15: System detects and enforces win/loss/draw conditions
- FR16: System promotes a piece to king on reaching the opponent's back row
- FR17: System plays as AI opponent with four difficulty levels (too easy, easy, medium, hard)
- FR18: User can change AI difficulty from settings at any time
- FR19: AI computes and executes moves without perceptible delay
- FR20: System displays text speech bubbles on pieces when a capture occurs
- FR21: System displays text speech bubbles when a piece is kinged
- FR22: System selects contextually appropriate phrases from a bilingual phrase library
- FR23: System pre-loads "DIAS" family catalog with faces extracted from source images
- FR24: User can view family catalog members (face, name) before starting a game
- FR25: Each family catalog stores a family name, city, and member list (face image + display name)
- FR26: System saves game state when app is backgrounded or closed
- FR27: User can resume a saved game on app relaunch
- FR28: User can abandon a saved game and start fresh
- FR29: User can immediately start a new game after completing one
- FR30: System displays all UI text, menus, and messages in the selected language
- FR31: System displays piece reaction phrases in the selected language
- FR32: User can switch language from settings with immediate effect
- FR33: System displays app version, author ("Bruno Dias"), and last modification date
- FR34: User can view an about/info screen with app metadata

### NonFunctional Requirements

- NFR1: App cold start to home screen in under 3 seconds on mid-range Android (3GB RAM, quad-core)
- NFR2: Game board interactive within 1 second of game start
- NFR3: Piece drag-and-drop latency under 50ms
- NFR4: AI move computation under 1 second on all difficulty levels
- NFR5: Speech bubbles appear/disappear within 1.5 seconds without blocking input
- NFR6: APK size under 50MB including bundled ML Kit model and DIAS assets
- NFR7: Memory usage under 200MB during gameplay
- NFR8: All user data stored exclusively on-device in app-internal storage
- NFR9: Zero network calls in v1.0
- NFR10: Location data stored locally only, never transmitted
- NFR11: App functions fully without internet connection
- NFR12: All interactive elements minimum 48x48dp touch target
- NFR13: Body text minimum 16sp, readable at arm's length on 7" tablet
- NFR14: Color contrast ratio at least 4.5:1 for all text
- NFR15: All menu items include icons alongside text
- NFR16: Board and pieces render correctly on 5" to 10" screens
- NFR17: Portrait and landscape orientation supported (board auto-adjusts)
- NFR18: No crashes or data loss on backgrounding/foregrounding
- NFR19: Game state persists through process kills and device restarts
- NFR20: Core gameplay unaffected when optional permissions (camera, location) are denied
- NFR21: Visually attractive, appealing, and addictive — polished UI with vibrant colors, smooth animations, modern look

### Additional Requirements (from PRD Technical Sections)

- Native Android app: Kotlin + Jetpack Compose
- Android 8.0+ (API 26+) target
- Google ML Kit Face Detection (on-device, bundled model) for DIAS face extraction at build time
- Room database for user profiles, family catalogs, game state, settings
- Internal app storage for processed face images
- SharedPreferences for language, difficulty, active user
- AI: Minimax with alpha-beta pruning, depth levels: Too Easy (1-2), Easy (3), Medium (5), Hard (7-8)
- Checkers: Standard international/English draughts, 8x8 board, 12 pieces per side, mandatory captures, multi-jump, kinging
- i18n via Android strings.xml per locale (en, pt-PT)
- ACCESS_COARSE_LOCATION for city detection
- APK signing and versioning from day one
- Version tracking: author "Bruno Dias", last modification date

### FR Coverage Map

| FR | Epic | Description |
|---|---|---|
| FR1 | Epic 2 | Name and age entry |
| FR2 | Epic 2 | Auto-difficulty by age |
| FR3 | Epic 2 | City via coarse location |
| FR4 | Epic 2 | Change profile from settings |
| FR5 | Epic 1 | Language switch |
| FR6 | Epic 4 | Game mode selection |
| FR7 | Epic 4 | Family catalog selection per side |
| FR8 | Epic 4 | Random piece assignment |
| FR9 | Epic 4 | Duplicate members if <12 |
| FR10 | Epic 4 | Random select 12 if >12 |
| FR11 | Epic 5 | 2D board with face pieces |
| FR12 | Epic 5 | Select piece, show valid moves |
| FR13 | Epic 5 | Drag to move |
| FR14 | Epic 5 | Checkers rules enforcement |
| FR15 | Epic 5 | Win/loss/draw detection |
| FR16 | Epic 5 | Kinging |
| FR17 | Epic 6 | AI with 4 difficulty levels |
| FR18 | Epic 2 | Change difficulty from settings |
| FR19 | Epic 6 | AI moves without delay |
| FR20 | Epic 7 | Speech bubbles on capture |
| FR21 | Epic 7 | Speech bubbles on kinging |
| FR22 | Epic 7 | Bilingual phrase selection |
| FR23 | Epic 3 | Pre-load DIAS catalog |
| FR24 | Epic 3 | View catalog members |
| FR25 | Epic 3 | Catalog data model |
| FR26 | Epic 8 | Save game state on background |
| FR27 | Epic 8 | Resume saved game |
| FR28 | Epic 8 | Abandon saved game |
| FR29 | Epic 8 | Instant replay |
| FR30 | Epic 1 | All UI text in selected language |
| FR31 | Epic 7 | Reaction phrases in selected language |
| FR32 | Epic 1 | Language switch with immediate effect |
| FR33 | Epic 1 | Display version/author/date |
| FR34 | Epic 1 | About/info screen |

## Epic List

### Epic 1: Project Foundation & App Shell
Users can launch the app, see a polished home screen, and access settings. Establishes the native Android project, navigation, i18n framework, and app metadata.
**FRs covered:** FR5, FR30, FR32, FR33, FR34
**NFRs addressed:** NFR1, NFR6, NFR8-11, NFR12-17, NFR21

### Epic 2: Onboarding & User Profile
New users can set up their profile (name, age, city) and get an auto-selected difficulty. Returning users can modify their settings.
**FRs covered:** FR1, FR2, FR3, FR4, FR18
**NFRs addressed:** NFR20

### Epic 3: Family Catalog System
The app pre-loads the DIAS family with extracted faces. Users can browse family members before a game. Catalog data model supports future families.
**FRs covered:** FR23, FR24, FR25
**Additional:** ML Kit face extraction pipeline for DIAS source images at build time

### Epic 4: Game Setup & Piece Assignment
Users can choose game mode (vs AI or 2-player), select families for each side, and have pieces randomly assigned from the catalog.
**FRs covered:** FR6, FR7, FR8, FR9, FR10

### Epic 5: Checkers Gameplay
Users can play a full game of checkers on a 2D board with family-face pieces — select pieces, see valid moves, drag to move, mandatory captures, multi-jumps, kinging, and win/loss detection.
**FRs covered:** FR11, FR12, FR13, FR14, FR15, FR16
**NFRs addressed:** NFR2, NFR3, NFR16, NFR17

### Epic 6: AI Opponent
Users can play against an AI with four difficulty levels. AI computes moves on a background thread with no perceptible delay.
**FRs covered:** FR17, FR19
**NFRs addressed:** NFR4

### Epic 7: Living Pieces
Pieces react to game events with bilingual text speech bubbles on captures and kinging — adding personality and humor to gameplay.
**FRs covered:** FR20, FR21, FR22, FR31
**NFRs addressed:** NFR5

### Epic 8: Game Session Management
Users can save/resume games, abandon saved games, and instantly replay. Game state persists through app lifecycle events.
**FRs covered:** FR26, FR27, FR28, FR29
**NFRs addressed:** NFR7, NFR18, NFR19

## Epic 1: Project Foundation & App Shell

Users can launch the app, see a polished home screen, and access settings with bilingual support.

### Story 1.1: Android Project Setup & Navigation Shell

As a user,
I want to launch the app and see a polished home screen with navigation,
So that I can access all app features.

**Acceptance Criteria:**

**Given** the app is installed on an Android 8.0+ device
**When** I launch it
**Then** I see a home screen with options: Play, Families, Settings, About
**And** navigation between screens works with back button support
**And** the UI meets NFR12-15 (48dp touch targets, 16sp text, 4.5:1 contrast, icons on all menu items)
**And** the app starts in under 3 seconds on a mid-range device (NFR1)

### Story 1.2: Bilingual Language Support

As a user,
I want to switch between English and Portuguese,
So that I can use the app in my preferred language.

**Acceptance Criteria:**

**Given** I am on any screen
**When** I change language in Settings
**Then** all UI text, menus, and messages immediately update to the selected language
**And** the preference persists across app restarts
**And** both en and pt-PT locales are fully translated via strings.xml

### Story 1.3: About Screen & App Metadata

As a user,
I want to see app information,
So that I know the version and author.

**Acceptance Criteria:**

**Given** I tap About from the home screen
**When** the screen loads
**Then** I see app version number, author "Bruno Dias", and last modification date

## Epic 2: Onboarding & User Profile

New users set up their profile and get personalized defaults. Returning users manage their settings.

### Story 2.1: First-Time Onboarding

As a new user,
I want to enter my name and age,
So that the app personalizes my experience.

**Acceptance Criteria:**

**Given** it is my first launch (no profile exists in Room database)
**When** the onboarding screen appears
**Then** I can enter my name and age
**And** the system auto-selects difficulty (age <=6: too easy, 7-9: easy, 10-14: medium, 15+: hard)
**And** my profile is saved to Room database
**And** I am navigated to the home screen

### Story 2.2: City Detection via Location

As a user,
I want the app to detect my city,
So that it appears in my profile and family catalog.

**Acceptance Criteria:**

**Given** I am onboarding or in settings
**When** location permission is granted
**Then** the system detects my city via ACCESS_COARSE_LOCATION and saves it locally
**And** if permission is denied, the app continues without city data (NFR20)
**And** location data is never transmitted externally (NFR10)

### Story 2.3: Profile & Settings Management

As a returning user,
I want to edit my name, age, and difficulty,
So that I can update my preferences.

**Acceptance Criteria:**

**Given** I open Settings
**When** I change any profile field (name, age, difficulty)
**Then** the change is saved immediately to Room database
**And** difficulty can be changed independently of age auto-selection

## Epic 3: Family Catalog System

The DIAS family is pre-loaded with extracted faces. Users can browse the catalog before playing.

### Story 3.1: DIAS Family Data Model & Pre-loaded Catalog

As a user,
I want the DIAS family pre-loaded when I install the app,
So that I can play immediately without setup.

**Acceptance Criteria:**

**Given** the app is freshly installed
**When** it initializes
**Then** the DIAS family catalog is available with family name ("DIAS"), city, and all members
**And** each member has a circular face crop image and display name
**And** faces are pre-extracted assets bundled in the APK from imgs/ source photos

### Story 3.2: Family Catalog Browse Screen

As a user,
I want to browse family members before a game,
So that I know who's in the catalog.

**Acceptance Criteria:**

**Given** I tap Families from the home screen
**When** I select a family
**Then** I see all members with their face image and display name in a scrollable grid
**And** the family name and city are displayed as a header

## Epic 4: Game Setup & Piece Assignment

Users choose how to play and which families compete. Pieces are randomly assigned for variety.

### Story 4.1: Game Mode Selection

As a user,
I want to choose how to play,
So that I can play vs AI or with a friend.

**Acceptance Criteria:**

**Given** I tap Play from the home screen
**When** the game setup screen appears
**Then** I can select "vs AI" or "2 Players" game mode
**And** the selection is clearly indicated with icons

### Story 4.2: Family Selection & Piece Assignment

As a user,
I want to pick families for each side and have pieces randomly assigned,
So that every game feels fresh.

**Acceptance Criteria:**

**Given** I have selected a game mode
**When** I choose a family for white pieces and a family for black pieces
**Then** 12 pieces per side are randomly assigned from the selected catalogs
**And** if a catalog has fewer than 12 members, faces are duplicated to fill 12 slots
**And** if a catalog has more than 12 members, 12 are randomly selected
**And** the game board launches with the assigned pieces

## Epic 5: Checkers Gameplay

Users play a complete game of checkers with family-face pieces on a 2D board.

### Story 5.1: 2D Board Rendering with Family Faces

As a user,
I want to see a checkers board with family faces on pieces,
So that I can play with my family's identity.

**Acceptance Criteria:**

**Given** a game has been set up with piece assignments
**When** the board renders
**Then** I see an 8x8 checkers board with 12 circular face pieces per side in standard starting positions
**And** the board renders correctly on 5"-10" screens (NFR16)
**And** both portrait and landscape orientations are supported (NFR17)
**And** the board is interactive within 1 second (NFR2)

### Story 5.2: Piece Selection & Move Highlighting

As a user,
I want to tap a piece and see where it can go,
So that I know my valid options.

**Acceptance Criteria:**

**Given** it is my turn
**When** I tap one of my pieces
**Then** all valid move squares are highlighted
**And** if I tap an invalid piece, empty square, or opponent's piece, nothing happens
**And** mandatory capture moves are visually distinguished

### Story 5.3: Drag-to-Move & Turn Management

As a user,
I want to drag pieces to move them,
So that gameplay feels natural and responsive.

**Acceptance Criteria:**

**Given** I have selected a piece with valid moves highlighted
**When** I drag it to a highlighted square
**Then** the piece moves with under 50ms latency (NFR3)
**And** the turn passes to the opponent (AI or second player in pass-and-play)
**And** if dragged to an invalid square, the piece snaps back

### Story 5.4: Checkers Rules Engine

As a user,
I want the game to enforce proper checkers rules,
So that the game is fair and correct.

**Acceptance Criteria:**

**Given** a game is in progress
**When** any move occurs
**Then** mandatory captures are enforced (must jump if a jump is available)
**And** multi-jump chains execute in sequence (player continues jumping if possible)
**And** pieces reaching the opponent's back row are promoted to king with a visual indicator
**And** kings can move and capture both forward and backward

### Story 5.5: Win/Loss/Draw Detection & Replay

As a user,
I want the game to end correctly and let me play again,
So that I know who won and can rematch instantly.

**Acceptance Criteria:**

**Given** a game is in progress
**When** a player has no pieces remaining or no valid moves available
**Then** the game ends with a clear win/loss announcement showing the winning side
**And** a "Play Again" button is prominently displayed
**And** tapping "Play Again" returns to game setup for a new match

## Epic 6: AI Opponent

Users play against an AI that scales from kid-friendly to adult-challenging difficulty.

### Story 6.1: Checkers AI with Difficulty Levels

As a user,
I want to play against a computer opponent at my skill level,
So that the game is fun and appropriately challenging.

**Acceptance Criteria:**

**Given** I selected "vs AI" game mode
**When** it is the AI's turn
**Then** the AI computes a move using minimax with alpha-beta pruning
**And** difficulty controls search depth: Too Easy (1-2), Easy (3), Medium (5), Hard (7-8)
**And** Too Easy mode makes occasional random moves to be beatable by young kids
**And** the AI move executes within 1 second on a mid-range device (NFR4)
**And** computation runs on a background thread so UI remains responsive

## Epic 7: Living Pieces

Pieces come alive with personality through bilingual speech bubble reactions during gameplay.

### Story 7.1: Speech Bubble Reactions

As a user,
I want pieces to react when captured or kinged,
So that the game feels alive, personal, and funny.

**Acceptance Criteria:**

**Given** a game is in progress
**When** a piece captures an opponent's piece
**Then** the capturing piece displays a brief text speech bubble (e.g., "Apanhei-te!" / "Got you!")
**And** when a piece is kinged, it displays a celebration bubble (e.g., "Sou o Rei!" / "I'm the King!")
**And** phrases are displayed in the currently selected app language
**And** 3-5 contextual phrases per event type are available, randomly selected each time
**And** bubbles appear for 1-1.5 seconds and do not block user input (NFR5)

## Epic 8: Game Session Management

Game state is preserved through app lifecycle events. Users can resume, abandon, or replay games.

### Story 8.1: Auto-Save & Resume

As a user,
I want my game saved automatically,
So that I never lose progress.

**Acceptance Criteria:**

**Given** a game is in progress
**When** the app is backgrounded, closed, or the device restarts
**Then** the complete game state is saved (board position, current turn, families, piece assignments)
**And** on next app launch, I am offered to "Resume Game" or "New Game"
**And** resuming restores the exact game state
**And** state persists through process kills and device restarts (NFR18-19)

### Story 8.2: Abandon Game & New Game Flow

As a user,
I want to quit a game or start fresh,
So that I'm never stuck in an unwanted game.

**Acceptance Criteria:**

**Given** a saved game exists or a game is in progress
**When** I choose to abandon the game
**Then** the saved state is cleared
**And** I return to the game setup screen
**And** after a completed game, "Play Again" navigates to game setup instantly
