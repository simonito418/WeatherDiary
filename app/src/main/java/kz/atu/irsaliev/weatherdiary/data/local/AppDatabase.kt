package kz.atu.irsaliev.weatherdiary.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import kz.atu.irsaliev.weatherdiary.model.City
import kz.atu.irsaliev.weatherdiary.model.Note

@Database(
    entities = [City::class, Note::class],
    version = 1,
    exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun cityDao(): CityDao

    abstract fun noteDao(): NoteDao

    companion object {
        private const val DATABASE_NAME = "weather_diary.db"

        @Volatile
        private var instance: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    DATABASE_NAME
                ).build().also { instance = it }
            }
        }
    }
}
