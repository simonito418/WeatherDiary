package kz.atu.irsaliev.weatherdiary.data.repository

import kotlinx.coroutines.flow.Flow
import kz.atu.irsaliev.weatherdiary.data.local.CityDao
import kz.atu.irsaliev.weatherdiary.data.local.NoteDao
import kz.atu.irsaliev.weatherdiary.model.City
import kz.atu.irsaliev.weatherdiary.model.Note

class CityRepository(
    private val cityDao: CityDao,
    private val noteDao: NoteDao
) {

    // ----- Қалалар -----

    fun observeCities(): Flow<List<City>> = cityDao.observeAll()

    suspend fun getCity(id: Long): City? = cityDao.getById(id)

    /** true, егер қала қосылса; false, егер дәл сондай координаттары бар қала бұрыннан бар болса. */
    suspend fun addCity(city: City): Boolean = cityDao.insert(city) != -1L

    suspend fun deleteCity(city: City) = cityDao.delete(city)

    suspend fun saveForecastCache(cityId: Long, json: String, cachedAt: Long) {
        cityDao.updateCache(cityId, json, cachedAt)
    }

    // ----- Ескертпелер -----

    fun observeNotes(cityId: Long): Flow<List<Note>> = noteDao.observeByCity(cityId)

    suspend fun getNote(id: Long): Note? = noteDao.getById(id)

    suspend fun addNote(
        cityId: Long,
        text: String,
        createdAt: Long = System.currentTimeMillis()
    ): Long = noteDao.insert(Note(cityId = cityId, text = text, createdAt = createdAt))

    suspend fun updateNote(note: Note) = noteDao.update(note)

    suspend fun deleteNote(note: Note) = noteDao.delete(note)
}
