package com.kalvimai.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "saved_notes")
data class SavedNote(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val content: String,
    val subject: String,
    val updatedAt: Long = System.currentTimeMillis()
)

@Dao
interface SavedNoteDao {
    @Query("SELECT * FROM saved_notes ORDER BY updatedAt DESC")
    fun observeAll(): Flow<List<SavedNote>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun save(note: SavedNote)

    @Query("DELETE FROM saved_notes WHERE id = :id")
    suspend fun delete(id: Long)
}

@Database(entities = [SavedNote::class], version = 1, exportSchema = true)
abstract class StudyDatabase : RoomDatabase() {
    abstract fun savedNoteDao(): SavedNoteDao
}
