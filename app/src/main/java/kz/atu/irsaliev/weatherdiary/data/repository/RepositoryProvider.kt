package kz.atu.irsaliev.weatherdiary.data.repository

import android.content.Context
import kz.atu.irsaliev.weatherdiary.data.local.AppDatabase

object RepositoryProvider {

    fun provideCityRepository(context: Context): CityRepository {
        val database = AppDatabase.getInstance(context)
        return CityRepository(database.cityDao(), database.noteDao())
    }
}
