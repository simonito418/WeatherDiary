package kz.atu.irsaliev.weatherdiary.ui.add

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import kz.atu.irsaliev.weatherdiary.data.repository.RepositoryProvider
import kz.atu.irsaliev.weatherdiary.model.City

enum class AddCityResult {
    ADDED,
    DUPLICATE
}

class AddCityViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = RepositoryProvider.provideCityRepository(application)

    private val _result = MutableLiveData<AddCityResult?>()
    val result: LiveData<AddCityResult?> = _result

    fun addCity(city: City) {
        viewModelScope.launch {
            _result.value = if (repository.addCity(city)) {
                AddCityResult.ADDED
            } else {
                AddCityResult.DUPLICATE
            }
        }
    }

    /** Нәтиже өңделгеннен кейін шақырылады, сонда экранды бұрғанда ол қайталанбайды. */
    fun consumeResult() {
        _result.value = null
    }
}
