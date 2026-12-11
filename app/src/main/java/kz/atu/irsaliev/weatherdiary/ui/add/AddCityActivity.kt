package kz.atu.irsaliev.weatherdiary.ui.add

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import kz.atu.irsaliev.weatherdiary.R
import kz.atu.irsaliev.weatherdiary.databinding.ActivityAddCityBinding
import kz.atu.irsaliev.weatherdiary.util.IntentKeys
import kz.atu.irsaliev.weatherdiary.util.applySystemBarsPadding

class AddCityActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddCityBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        binding = ActivityAddCityBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.root.applySystemBarsPadding()

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setTitle(R.string.title_add_city)

        binding.buttonAddTest.setOnClickListener {
            val result = Intent().apply {
                putExtra(IntentKeys.CITY_NAME, "Almaty")
                putExtra(IntentKeys.COUNTRY, "Kazakhstan")
                putExtra(IntentKeys.LATITUDE, 43.25)
                putExtra(IntentKeys.LONGITUDE, 76.95)
            }
            setResult(RESULT_OK, result)
            finish()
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
