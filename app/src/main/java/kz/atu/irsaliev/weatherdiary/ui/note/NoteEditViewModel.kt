package kz.atu.irsaliev.weatherdiary.ui.note

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import kz.atu.irsaliev.weatherdiary.data.repository.RepositoryProvider
import kz.atu.irsaliev.weatherdiary.model.Note
import kz.atu.irsaliev.weatherdiary.util.IntentKeys

class NoteEditViewModel(
    application: Application,
    savedStateHandle: SavedStateHandle
) : AndroidViewModel(application) {

    private val repository = RepositoryProvider.provideCityRepository(application)

    val cityId: Long = savedStateHandle.get<Long>(IntentKeys.CITY_ID) ?: -1L
    val noteId: Long = savedStateHandle.get<Long>(IntentKeys.NOTE_ID) ?: -1L

    val isEditing: Boolean
        get() = noteId != -1L

    /** Мәтін өріске бір рет қана салынады, сонда экранды бұрғанда пайдаланушы жазғаны жоғалмайды. */
    var textInitialized: Boolean = false

    private val _note = MutableLiveData<Note?>()
    val note: LiveData<Note?> = _note

    private val _finished = MutableLiveData(false)
    val finished: LiveData<Boolean> = _finished

    init {
        if (isEditing) {
            viewModelScope.launch {
                _note.value = repository.getNote(noteId)
            }
        }
    }

    fun save(text: String) {
        val trimmed = text.trim()
        viewModelScope.launch {
            if (isEditing) {
                val current = _note.value ?: repository.getNote(noteId)
                if (current != null) {
                    repository.updateNote(current.copy(text = trimmed))
                }
            } else {
                repository.addNote(cityId, trimmed)
            }
            _finished.value = true
        }
    }

    fun delete() {
        viewModelScope.launch {
            val current = _note.value ?: repository.getNote(noteId)
            if (current != null) {
                repository.deleteNote(current)
            }
            _finished.value = true
        }
    }
}
