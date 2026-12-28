package org.example.notes.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

/**
 * NoteDao (Data Access Object) defines database interaction methods for the notes table.
 * Room automatically generates the SQL query implementations for this interface at compile time.
 */
@Dao
interface NoteDao {

    /**
     * Retrieves all notes from the database ordered by id descending.
     * Returns a Flow, which is a reactive stream that emits updates whenever the database changes.
     */
    @Query("SELECT * FROM notes ORDER BY id DESC")
    fun getAll(): Flow<List<Note>>

    /**
     * Searches notes whose title or description contains the query string.
     */
    @Query("SELECT * FROM notes WHERE title LIKE '%' || :query || '%' OR description LIKE '%' || :query || '%' ORDER BY id DESC")
    fun searchNotes(query: String): Flow<List<Note>>

    /**
     * Inserts a note into the database. If a note with the same primary key exists, it replaces it.
     * Marked as a suspend function so it runs asynchronously on a background coroutine dispatcher.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(note: Note)

    /**
     * Deletes a specific note from the database.
     * Marked as a suspend function to run off the main UI thread.
     */
    @Delete
    suspend fun delete(note: Note)
}
