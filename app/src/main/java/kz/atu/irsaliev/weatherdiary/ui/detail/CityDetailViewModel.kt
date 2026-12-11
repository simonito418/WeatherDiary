package kz.atu.irsaliev.weatherdiary.ui.detail

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import kz.atu.irsaliev.weatherdiary.data.repository.RepositoryProvider
import kz.atu.irsaliev.weatherdiary.model.Note
import kz.atu.irsaliev.weatherdiary.util.IntentKeys

class CityDetailViewModel(
    application: Application,
    savedStateHandle: SavedStateHandle
) : AndroidViewModel(application) {

    private val repository = RepositoryProvider.provideCityRepository(application)

    val cityId: Long = savedStateHandle.get<Long>(IntentKeys.CITY_ID) ?: -1L

    val notes: LiveData<List<Note>> = repository.observeNotes(cityId).asLiveData()

    fun deleteNote(note: Note) {
        viewModelScope.launch {
            repository.deleteNote(note)
        }
    }
}
