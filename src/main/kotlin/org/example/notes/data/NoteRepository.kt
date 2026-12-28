package org.example.notes.data

import kotlinx.coroutines.flow.Flow

/**
 * NoteRepository acts as a clean middle layer between the ViewModel and the NoteDao.
 * It abstracts data sources so the rest of the app doesn't need to know about database implementation details.
 */
class NoteRepository(private val noteDao: NoteDao) {

    // Exposes all notes as a reactive Flow stream from the DAO
    val allNotes: Flow<List<Note>> = noteDao.getAll()

    // Searches notes matching query string
    fun searchNotes(query: String): Flow<List<Note>> {
        return noteDao.searchNotes(query)
    }

    // Inserts or updates a note in the database asynchronously
    suspend fun insert(note: Note) {
        noteDao.insert(note)
    }

    // Deletes a note from the database asynchronously
    suspend fun delete(note: Note) {
        noteDao.delete(note)
    }
}
