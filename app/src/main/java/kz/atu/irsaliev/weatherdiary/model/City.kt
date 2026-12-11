package kz.atu.irsaliev.weatherdiary.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "cities",
    indices = [Index(value = ["latitude", "longitude"], unique = true)]
)
data class City(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val country: String,
    val latitude: Double,
    val longitude: Double,
    @ColumnInfo(name = "cached_forecast_json")
    val cachedForecastJson: String? = null,
    @ColumnInfo(name = "cached_at")
    val cachedAt: Long? = null
)
