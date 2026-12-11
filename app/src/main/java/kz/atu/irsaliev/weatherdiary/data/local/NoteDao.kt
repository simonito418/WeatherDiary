package kz.atu.irsaliev.weatherdiary.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow
import kz.atu.irsaliev.weatherdiary.model.Note

@Dao
interface NoteDao {

    @Insert
    suspend fun insert(note: Note): Long

    @Update
    suspend fun update(note: Note)

    @Delete
    suspend fun delete(note: Note)

    @Query("SELECT * FROM notes WHERE city_id = :cityId ORDER BY created_at DESC")
    fun observeByCity(cityId: Long): Flow<List<Note>>

    @Query("SELECT * FROM notes WHERE id = :id")
    suspend fun getById(id: Long): Note?

    @Query("SELECT COUNT(*) FROM notes WHERE city_id = :cityId")
    suspend fun countByCity(cityId: Long): Int
}
