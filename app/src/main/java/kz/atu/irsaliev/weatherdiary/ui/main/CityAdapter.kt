package kz.atu.irsaliev.weatherdiary.ui.main

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import kz.atu.irsaliev.weatherdiary.databinding.ItemCityBinding
import kz.atu.irsaliev.weatherdiary.model.City
import java.util.Locale

class CityAdapter(
    private val onCityClick: (City) -> Unit,
    private val onDeleteClick: (City) -> Unit
) : ListAdapter<City, CityAdapter.CityViewHolder>(DIFF_CALLBACK) {

    class CityViewHolder(val binding: ItemCityBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CityViewHolder {
        val binding = ItemCityBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CityViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CityViewHolder, position: Int) {
        val city = getItem(position)
        val coordinates = String.format(Locale.US, "%.2f, %.2f", city.latitude, city.longitude)

        holder.binding.textCityName.text = city.name
        holder.binding.textSubtitle.text = if (city.country.isBlank()) {
            coordinates
        } else {
            "${city.country} · $coordinates"
        }
        holder.binding.root.setOnClickListener { onCityClick(city) }
        holder.binding.buttonDelete.setOnClickListener { onDeleteClick(city) }
    }

    companion object {
        private val DIFF_CALLBACK = object : DiffUtil.ItemCallback<City>() {
            override fun areItemsTheSame(oldItem: City, newItem: City): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(oldItem: City, newItem: City): Boolean {
                return oldItem == newItem
            }
        }
    }
}
