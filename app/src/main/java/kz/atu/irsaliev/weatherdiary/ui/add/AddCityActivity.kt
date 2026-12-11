package kz.atu.irsaliev.weatherdiary.ui.add

import android.os.Bundle
import android.view.MenuItem
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import kz.atu.irsaliev.weatherdiary.R
import kz.atu.irsaliev.weatherdiary.databinding.ActivityAddCityBinding
import kz.atu.irsaliev.weatherdiary.model.City
import kz.atu.irsaliev.weatherdiary.ui.common.messageRes
import kz.atu.irsaliev.weatherdiary.util.Validator
import kz.atu.irsaliev.weatherdiary.util.applySystemBarsPadding

class AddCityActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddCityBinding
    private val viewModel: AddCityViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        binding = ActivityAddCityBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.root.applySystemBarsPadding()

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setTitle(R.string.title_add_city)

        binding.buttonSave.setOnClickListener { trySave() }

        viewModel.result.observe(this) { result ->
            when (result) {
                AddCityResult.ADDED -> {
                    viewModel.consumeResult()
                    Toast.makeText(this, R.string.toast_city_added, Toast.LENGTH_SHORT).show()
                    finish()
                }
                AddCityResult.DUPLICATE -> {
                    viewModel.consumeResult()
                    binding.layoutName.error = getString(R.string.error_city_duplicate)
                }
                null -> Unit
            }
        }
    }

    private fun trySave() {
        val name = binding.editName.text?.toString().orEmpty()
        val country = binding.editCountry.text?.toString().orEmpty()
        val latitudeText = binding.editLatitude.text?.toString().orEmpty()
        val longitudeText = binding.editLongitude.text?.toString().orEmpty()

        val nameError = Validator.validateCityName(name)
        val countryError = Validator.validateCountry(country)
        val latitudeError = Validator.validateLatitude(latitudeText)
        val longitudeError = Validator.validateLongitude(longitudeText)

        binding.layoutName.error = nameError?.let { getString(it.messageRes()) }
        binding.layoutCountry.error = countryError?.let { getString(it.messageRes()) }
        binding.layoutLatitude.error = latitudeError?.let { getString(it.messageRes()) }
        binding.layoutLongitude.error = longitudeError?.let { getString(it.messageRes()) }

        val hasErrors = listOf(nameError, countryError, latitudeError, longitudeError)
            .any { it != null }
        if (hasErrors) return

        val latitude = Validator.parseCoordinate(latitudeText) ?: return
        val longitude = Validator.parseCoordinate(longitudeText) ?: return

        viewModel.addCity(
            City(
                name = name.trim(),
                country = country.trim(),
                latitude = latitude,
                longitude = longitude
            )
        )
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == android.R.id.home) {
            finish()
            return true
        }
        return super.onOptionsItemSelected(item)
    }
}
