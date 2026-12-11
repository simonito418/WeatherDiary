package kz.atu.irsaliev.weatherdiary.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow
import kz.atu.irsaliev.weatherdiary.model.City

@Dao
interface CityDao {

    /** Қайтарады: жаңа жолдың id-і, ал қала қайталанса (бірдей координаттар) -1. */
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(city: City): Long

    @Update
    suspend fun update(city: City)

    @Delete
    suspend fun delete(city: City)

    @Query("SELECT * FROM cities ORDER BY name COLLATE NOCASE ASC")
    fun observeAll(): Flow<List<City>>

    @Query("SELECT * FROM cities WHERE id = :id")
    suspend fun getById(id: Long): City?

    @Query("SELECT COUNT(*) FROM cities")
    suspend fun count(): Int

    @Query(
        "UPDATE cities SET cached_forecast_json = :json, cached_at = :cachedAt WHERE id = :cityId"
    )
    suspend fun updateCache(cityId: Long, json: String, cachedAt: Long)
}
