package kz.atu.irsaliev.weatherdiary.ui.main

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kz.atu.irsaliev.weatherdiary.R
import kz.atu.irsaliev.weatherdiary.databinding.ActivityMainBinding
import kz.atu.irsaliev.weatherdiary.model.City
import kz.atu.irsaliev.weatherdiary.ui.add.AddCityActivity
import kz.atu.irsaliev.weatherdiary.ui.detail.CityDetailActivity
import kz.atu.irsaliev.weatherdiary.ui.settings.SettingsActivity
import kz.atu.irsaliev.weatherdiary.util.IntentKeys
import kz.atu.irsaliev.weatherdiary.util.applySystemBarsPadding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: CityAdapter
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.root.applySystemBarsPadding()
        setSupportActionBar(binding.toolbar)

        adapter = CityAdapter(
            onCityClick = { city -> openCity(city) },
            onDeleteClick = { city -> confirmDelete(city) }
        )
        binding.recyclerCities.layoutManager = LinearLayoutManager(this)
        binding.recyclerCities.adapter = adapter

        viewModel.cities.observe(this) { cities ->
            adapter.submitList(cities)
            binding.textEmpty.visibility = if (cities.isEmpty()) View.VISIBLE else View.GONE
        }

        binding.fabAddCity.setOnClickListener {
            startActivity(Intent(this, AddCityActivity::class.java))
        }
    }

    private fun openCity(city: City) {
        val intent = Intent(this, CityDetailActivity::class.java).apply {
            putExtra(IntentKeys.CITY_ID, city.id)
            putExtra(IntentKeys.CITY_NAME, city.name)
        }
        startActivity(intent)
    }

    private fun confirmDelete(city: City) {
        MaterialAlertDialogBuilder(this)
            .setTitle(R.string.dialog_delete_city_title)
            .setMessage(getString(R.string.dialog_delete_city_message, city.name))
            .setNegativeButton(R.string.action_cancel, null)
            .setPositiveButton(R.string.action_delete) { _, _ ->
                viewModel.deleteCity(city)
            }
            .show()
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
