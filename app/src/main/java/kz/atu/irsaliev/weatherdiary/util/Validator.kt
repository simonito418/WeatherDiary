package kz.atu.irsaliev.weatherdiary.util

enum class ValidationError {
    EMPTY,
    TOO_LONG,
    NOT_A_NUMBER,
    OUT_OF_RANGE
}

object Validator {

    const val CITY_NAME_MAX_LENGTH = 60
    const val COUNTRY_MAX_LENGTH = 60
    const val NOTE_MAX_LENGTH = 500

    private const val MIN_LATITUDE = -90.0
    private const val MAX_LATITUDE = 90.0
    private const val MIN_LONGITUDE = -180.0
    private const val MAX_LONGITUDE = 180.0

    fun validateCityName(name: String): ValidationError? {
        val trimmed = name.trim()
        return when {
            trimmed.isEmpty() -> ValidationError.EMPTY
            trimmed.length > CITY_NAME_MAX_LENGTH -> ValidationError.TOO_LONG
            else -> null
        }
    }

    /** Ел міндетті емес өріс: бос болуы мүмкін, бірақ тым ұзын болмауы керек. */
    fun validateCountry(country: String): ValidationError? {
        return if (country.trim().length > COUNTRY_MAX_LENGTH) ValidationError.TOO_LONG else null
    }

    fun validateLatitude(input: String): ValidationError? {
        return validateRange(input, MIN_LATITUDE, MAX_LATITUDE)
    }

    fun validateLongitude(input: String): ValidationError? {
        return validateRange(input, MIN_LONGITUDE, MAX_LONGITUDE)
    }

    fun validateNoteText(text: String): ValidationError? {
        val trimmed = text.trim()
        return when {
            trimmed.isEmpty() -> ValidationError.EMPTY
            trimmed.length > NOTE_MAX_LENGTH -> ValidationError.TOO_LONG
            else -> null
        }
    }

    /** Үтірді де (43,25), нүктені де (43.25) қабылдайды. Жарамсыз мәнде null қайтарады. */
    fun parseCoordinate(input: String): Double? {
        return input.trim().replace(',', '.').toDoubleOrNull()?.takeIf { it.isFinite() }
    }

    private fun validateRange(input: String, min: Double, max: Double): ValidationError? {
        if (input.isBlank()) return ValidationError.EMPTY
        val value = parseCoordinate(input) ?: return ValidationError.NOT_A_NUMBER
        return if (value < min || value > max) ValidationError.OUT_OF_RANGE else null
    }
}
