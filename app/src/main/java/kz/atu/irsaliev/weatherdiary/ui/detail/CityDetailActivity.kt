package kz.atu.irsaliev.weatherdiary.ui.detail

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import kz.atu.irsaliev.weatherdiary.R
import kz.atu.irsaliev.weatherdiary.databinding.ActivityCityDetailBinding
import kz.atu.irsaliev.weatherdiary.ui.note.NoteEditActivity
import kz.atu.irsaliev.weatherdiary.util.IntentKeys
import kz.atu.irsaliev.weatherdiary.util.applySystemBarsPadding

class CityDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCityDetailBinding
    private var cityId: Long = -1L

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        binding = ActivityCityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.root.applySystemBarsPadding()

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setTitle(R.string.title_city_detail)

        cityId = intent.getLongExtra(IntentKeys.CITY_ID, -1L)
        val cityName = intent.getStringExtra(IntentKeys.CITY_NAME).orEmpty()
        binding.textCityName.text = getString(R.string.detail_city_label, cityName)

        binding.buttonOpenNote.setOnClickListener {
            val noteIntent = Intent(this, NoteEditActivity::class.java).apply {
                putExtra(IntentKeys.CITY_ID, cityId)
                putExtra(IntentKeys.NOTE_ID, -1L)
            }
            startActivity(noteIntent)
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == android.R.id.home) {
            finish()
            return true
        }
        return super.onOptionsItemSelected(item)
    }
}
