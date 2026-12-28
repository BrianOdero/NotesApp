package org.example.notes.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import org.example.notes.data.Note
import org.example.notes.data.NoteRepository
import java.util.UUID

/**
 * NoteViewModel manages UI-related data and survives configuration changes (like screen rotation).
 * It communicates with the NoteRepository to fetch and modify data safely on background coroutine scopes.
 */
class NoteViewModel(private val repository: NoteRepository) : ViewModel() {

    // Internal MutableStateFlow for search query
    private val _searchQuery = MutableStateFlow("")

    // Regular String property for easy text field binding in Compose
    var searchQuery by mutableStateOf("")
        private set

    // Currently selected note for editing (null means adding a new note)
    var selectedNote by mutableStateOf<Note?>(null)
        private set

    // Reactive notes stream that switches between all notes and filtered search results
    @OptIn(ExperimentalCoroutinesApi::class)
    val notes: StateFlow<List<Note>> = _searchQuery
        .flatMapLatest { query ->
            if (query.isBlank()) {
                repository.allNotes
            } else {
                repository.searchNotes(query)
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun updateSearchQuery(query: String) {
        searchQuery = query
        _searchQuery.value = query
    }

    fun selectNoteForEditing(note: Note?) {
        selectedNote = note
    }

    /**
     * Saves a note (inserts new if selectedNote is null, updates existing if selectedNote is present).
     */
    fun saveNote(title: String, description: String) {
        viewModelScope.launch {
            val note = if (selectedNote != null) {
                selectedNote!!.copy(title = title, description = description, timestamp = System.currentTimeMillis())
            } else {
                Note(
                    id = UUID.randomUUID().toString(),
                    title = title,
                    description = description
                )
            }
            repository.insert(note)
            selectedNote = null
        }
    }

    /**
     * Deletes an existing note from the database via repository.
     */
    fun deleteNote(note: Note) {
        viewModelScope.launch {
            repository.delete(note)
        }
    }
}
