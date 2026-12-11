package kz.atu.irsaliev.weatherdiary.ui.main

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import kz.atu.irsaliev.weatherdiary.data.repository.RepositoryProvider
import kz.atu.irsaliev.weatherdiary.model.City

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = RepositoryProvider.provideCityRepository(application)

    val cities: LiveData<List<City>> = repository.observeCities().asLiveData()

    fun deleteCity(city: City) {
        viewModelScope.launch {
            repository.deleteCity(city)
        }
    }
}
