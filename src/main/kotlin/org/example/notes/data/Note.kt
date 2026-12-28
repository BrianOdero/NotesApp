package org.example.notes.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Note represents an individual note entity stored in the SQLite database table named "notes".
 * A data class in Kotlin is used primarily to hold data states.
 */
@Entity(tableName = "notes")
data class Note(
    @PrimaryKey val id: String,          // Unique primary key identifier for each note
    val title: String,                  // Title heading of the note
    val description: String,            // Main body content of the note
    val timestamp: Long = System.currentTimeMillis() // Time when note was created or updated
)
