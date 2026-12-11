package kz.atu.irsaliev.weatherdiary.ui.main

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import kz.atu.irsaliev.weatherdiary.R
import kz.atu.irsaliev.weatherdiary.databinding.ActivityMainBinding
import kz.atu.irsaliev.weatherdiary.ui.add.AddCityActivity
import kz.atu.irsaliev.weatherdiary.ui.detail.CityDetailActivity
import kz.atu.irsaliev.weatherdiary.ui.settings.SettingsActivity
import kz.atu.irsaliev.weatherdiary.util.IntentKeys
import kz.atu.irsaliev.weatherdiary.util.applySystemBarsPadding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val addCityLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val cityName = result.data?.getStringExtra(IntentKeys.CITY_NAME).orEmpty()
            binding.textPlaceholder.text = getString(R.string.placeholder_city_added, cityName)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.root.applySystemBarsPadding()
        setSupportActionBar(binding.toolbar)

        binding.fabAddCity.setOnClickListener {
            addCityLauncher.launch(Intent(this, AddCityActivity::class.java))
        }

        binding.buttonOpenDetail.setOnClickListener {
            val intent = Intent(this, CityDetailActivity::class.java).apply {
                putExtra(IntentKeys.CITY_ID, 1L)
                putExtra(IntentKeys.CITY_NAME, "Almaty")
            }
            startActivity(intent)
        }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_settings -> {
                startActivity(Intent(this, SettingsActivity::class.java))
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}
