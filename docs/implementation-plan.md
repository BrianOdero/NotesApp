# Implementation Plan: 1.1 Notes App (Android, Jetpack Compose & Room)

## Context
The goal is to build a fully functional Android Notes App from scratch to master Kotlin fundamentals, Jetpack Compose, state management (`remember`, `mutableStateOf`, `StateFlow`), LazyColumn, CRUD operations, and Room Database persistence, following the user's 5-phase roadmap.

---

## Proposed Architecture & Recommended Approach

1. **Architecture**: MVVM (Model-View-ViewModel) with Unidirectional Data Flow (UDF).
2. **UI Framework**: Jetpack Compose and Material 3 (`Scaffold`, `TopAppBar`, `FloatingActionButton`, `LazyColumn`, `OutlinedTextField`, confirmation dialogs).
3. **Data Persistence**: Room Database (`@Entity`, `@Dao`, `@Database`) with Kotlin Coroutines and `Flow`.
4. **State Management**: `StateFlow` in `ViewModel` collected as Compose state (`collectAsState()`).

---

## Phase-by-Phase Implementation Steps

### Phase 1: Project Configuration & Android/Compose Setup
- Configure Gradle files (`build.gradle.kts`, app-level build setup) for Android application plugin, Kotlin Android, Jetpack Compose, and Room / KSP.
- Set up package structure under `org.example.notes`.

### Phase 2: Data Persistence Layer (Room Database)
- **`Note.kt`**: Entity data class with id, title, content, timestamp, and category.
- **`NoteDao.kt`**: Data Access Object with suspend/Flow methods for insert, update, delete, get all notes, get note by id, and search.
- **`NoteDatabase.kt`**: RoomDatabase abstract singleton.
- **`NoteRepository.kt`**: Repository wrapper around DAO.

### Phase 3: ViewModel & State Management
- **`NoteViewModel.kt`**: Exposes UI state (`notes`, `searchQuery`, selected note) using `StateFlow` and handles background coroutines for CRUD operations.

### Phase 4: UI Development (Compose Screens & Navigation)
- **`MainActivity.kt`**: Host activity with Compose Navigation setup.
- **`HomeScreen.kt`**: Material 3 Scaffold, TopAppBar with search toggle, FloatingActionButton for adding notes, and LazyColumn displaying note cards.
- **`AddEditNoteScreen.kt`**: Form screen with text fields for title and content, saving/updating notes.

### Phase 5: Application Improvements & Polish
- Add search functionality, sorting, category filtering, dark mode support, and confirmation dialogs before deleting notes.

---

## Critical Files to Create
- `docs/implementation-plan.md`
- `Index.md`
- `Session.md`
- `CLAUDE.md`
- `README.md`
- `src/main/kotlin/org/example/notes/data/Note.kt`
- `src/main/kotlin/org/example/notes/data/NoteDao.kt`
- `src/main/kotlin/org/example/notes/data/NoteDatabase.kt`
- `src/main/kotlin/org/example/notes/data/NoteRepository.kt`
- `src/main/kotlin/org/example/notes/ui/NoteViewModel.kt`
- `src/main/kotlin/org/example/notes/ui/screens/HomeScreen.kt`
- `src/main/kotlin/org/example/notes/ui/screens/AddEditNoteScreen.kt`
- `src/main/kotlin/org/example/notes/MainActivity.kt`

---

## Verification & Testing
- Build project via Gradle (`./gradlew assembleDebug` or IDE build).
- Verify end-to-end functionality (adding, editing, deleting notes, search, and local persistence across app restarts).
