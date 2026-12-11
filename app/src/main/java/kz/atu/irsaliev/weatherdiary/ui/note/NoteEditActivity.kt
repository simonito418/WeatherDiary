package kz.atu.irsaliev.weatherdiary.ui.note

import android.os.Bundle
import android.view.MenuItem
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import kz.atu.irsaliev.weatherdiary.R
import kz.atu.irsaliev.weatherdiary.databinding.ActivityNoteEditBinding
import kz.atu.irsaliev.weatherdiary.util.IntentKeys
import kz.atu.irsaliev.weatherdiary.util.applySystemBarsPadding

class NoteEditActivity : AppCompatActivity() {

    private lateinit var binding: ActivityNoteEditBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        binding = ActivityNoteEditBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.root.applySystemBarsPadding()

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setTitle(R.string.title_note_edit)

        val cityId = intent.getLongExtra(IntentKeys.CITY_ID, -1L)
        binding.textCityId.text = getString(R.string.note_city_label, cityId)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == android.R.id.home) {
            finish()
            return true
        }
        return super.onOptionsItemSelected(item)
    }
}
