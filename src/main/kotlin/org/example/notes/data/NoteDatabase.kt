package org.example.notes.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

/**
 * NoteDatabase is the abstract Room database controller for our application.
 * It holds the database configuration and serves as the main access point to the underlying SQLite connection.
 */
@Database(entities = [Note::class], version = 1, exportSchema = false)
abstract class NoteDatabase : RoomDatabase() {

    // Abstract method to provide access to NoteDao database operations
    abstract fun noteDao(): NoteDao

    companion object {
        // Volatile ensures singleton instance is immediately visible across threads
        @Volatile private var INSTANCE: NoteDatabase? = null

        /**
         * Returns the singleton instance of the database, creating it if it doesn't already exist.
         * Uses synchronized locking to prevent multiple threads from creating separate database instances.
         */
        fun getDatabase(context: Context): NoteDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    NoteDatabase::class.java,
                    "notes.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
