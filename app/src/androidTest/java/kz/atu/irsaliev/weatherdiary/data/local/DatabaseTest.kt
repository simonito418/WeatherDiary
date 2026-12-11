package kz.atu.irsaliev.weatherdiary.data.local

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import kz.atu.irsaliev.weatherdiary.data.repository.CityRepository
import kz.atu.irsaliev.weatherdiary.model.City
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class DatabaseTest {

    private lateinit var db: AppDatabase
    private lateinit var cityDao: CityDao
    private lateinit var noteDao: NoteDao
    private lateinit var repository: CityRepository

    @Before
    fun createDb() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java).build()
        cityDao = db.cityDao()
        noteDao = db.noteDao()
        repository = CityRepository(cityDao, noteDao)
    }

    @After
    fun closeDb() {
        db.close()
    }

    private fun almaty() = City(
        name = "Almaty", country = "Kazakhstan", latitude = 43.25, longitude = 76.95
    )

    private fun astana() = City(
        name = "Astana", country = "Kazakhstan", latitude = 51.18, longitude = 71.45
    )

    @Test
    fun insertCity_thenReadBack() = runBlocking {
        val id = cityDao.insert(almaty())
        val loaded = cityDao.getById(id)
        assertNotNull(loaded)
        assertEquals("Almaty", loaded!!.name)
        assertEquals(76.95, loaded.longitude, 0.0001)
    }

    @Test
    fun insertDuplicateCoordinates_isIgnored() = runBlocking {
        assertTrue(repository.addCity(almaty()))
        assertFalse(repository.addCity(almaty()))
        assertEquals(1, cityDao.count())
    }

    @Test
    fun observeAll_returnsCitiesSortedByName() = runBlocking {
        cityDao.insert(astana())
        cityDao.insert(almaty())
        val names = cityDao.observeAll().first().map { it.name }
        assertEquals(listOf("Almaty", "Astana"), names)
    }

    @Test
    fun updateCity_changesStoredValues() = runBlocking {
        val id = cityDao.insert(almaty())
        val original = cityDao.getById(id)!!
        cityDao.update(original.copy(name = "Алматы"))
        assertEquals("Алматы", cityDao.getById(id)!!.name)
    }

    @Test
    fun deleteCity_removesIt() = runBlocking {
        val id = cityDao.insert(almaty())
        cityDao.delete(cityDao.getById(id)!!)
        assertNull(cityDao.getById(id))
        assertEquals(0, cityDao.count())
    }

    @Test
    fun deleteCity_cascadesToNotes() = runBlocking {
        val cityId = cityDao.insert(almaty())
        repository.addNote(cityId, "Бірінші ескертпе")
        repository.addNote(cityId, "Екінші ескертпе")
        assertEquals(2, noteDao.countByCity(cityId))

        cityDao.delete(cityDao.getById(cityId)!!)
        assertEquals(0, noteDao.countByCity(cityId))
    }

    @Test
    fun addNote_thenObserveByCity_newestFirst() = runBlocking {
        val cityId = cityDao.insert(almaty())
        repository.addNote(cityId, "ескі", createdAt = 1_000L)
        repository.addNote(cityId, "жаңа", createdAt = 2_000L)
        val texts = repository.observeNotes(cityId).first().map { it.text }
        assertEquals(listOf("жаңа", "ескі"), texts)
    }

    @Test
    fun updateNote_changesText() = runBlocking {
        val cityId = cityDao.insert(almaty())
        val noteId = repository.addNote(cityId, "бастапқы")
        val note = repository.getNote(noteId)!!
        repository.updateNote(note.copy(text = "өзгертілген"))
        assertEquals("өзгертілген", repository.getNote(noteId)!!.text)
    }

    @Test
    fun deleteNote_removesOnlyThatNote() = runBlocking {
        val cityId = cityDao.insert(almaty())
        val firstId = repository.addNote(cityId, "бірінші")
        repository.addNote(cityId, "екінші")
        repository.deleteNote(repository.getNote(firstId)!!)
        assertEquals(1, noteDao.countByCity(cityId))
        assertNull(repository.getNote(firstId))
    }

    @Test
    fun notesOfOtherCity_areNotMixed() = runBlocking {
        val almatyId = cityDao.insert(almaty())
        val astanaId = cityDao.insert(astana())
        repository.addNote(almatyId, "Алматы туралы")
        repository.addNote(astanaId, "Астана туралы")
        val almatyNotes = repository.observeNotes(almatyId).first()
        assertEquals(1, almatyNotes.size)
        assertEquals("Алматы туралы", almatyNotes[0].text)
    }

    @Test
    fun saveForecastCache_storesJsonAndTime() = runBlocking {
        val id = cityDao.insert(almaty())
        repository.saveForecastCache(id, "{\"ok\":true}", 12345L)
        val loaded = repository.getCity(id)!!
        assertEquals("{\"ok\":true}", loaded.cachedForecastJson)
        assertEquals(12345L, loaded.cachedAt)
    }
}
