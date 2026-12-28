package org.example.notes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import org.example.notes.data.NoteDatabase
import org.example.notes.data.NoteRepository
import org.example.notes.ui.NoteViewModel
import org.example.notes.ui.screens.AddEditNoteScreen
import org.example.notes.ui.screens.HomeScreen

/**
 * MainActivity is the main entry point activity for our Android app.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialize Room Database, Repository, and ViewModel
        val database = NoteDatabase.getDatabase(applicationContext)
        val repository = NoteRepository(database.noteDao())
        val viewModel = NoteViewModel(repository)

        setContent {
            MaterialTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    var isAddingNote by remember { mutableStateOf(false) }

                    if (isAddingNote) {
                        AddEditNoteScreen(
                            viewModel = viewModel,
                            onSaveSuccess = { isAddingNote = false }
                        )
                    } else {
                        HomeScreen(
                            viewModel = viewModel,
                            onAddNoteClick = {
                                viewModel.selectNoteForEditing(null)
                                isAddingNote = true
                            },
                            onNoteClick = { note ->
                                viewModel.selectNoteForEditing(note)
                                isAddingNote = true
                            }
                        )
                    }
                }
            }
        }
    }
}
