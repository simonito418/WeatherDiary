package kz.atu.irsaliev.weatherdiary.util

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class ValidatorTest {

    // ----- Қала атауы -----

    @Test
    fun cityName_valid_returnsNull() {
        assertNull(Validator.validateCityName("Almaty"))
    }

    @Test
    fun cityName_empty_returnsEmpty() {
        assertEquals(ValidationError.EMPTY, Validator.validateCityName(""))
    }

    @Test
    fun cityName_onlySpaces_returnsEmpty() {
        assertEquals(ValidationError.EMPTY, Validator.validateCityName("     "))
    }

    @Test
    fun cityName_maxLength_isAccepted() {
        assertNull(Validator.validateCityName("a".repeat(Validator.CITY_NAME_MAX_LENGTH)))
    }

    @Test
    fun cityName_overMaxLength_returnsTooLong() {
        assertEquals(
            ValidationError.TOO_LONG,
            Validator.validateCityName("a".repeat(Validator.CITY_NAME_MAX_LENGTH + 1))
        )
    }

    // ----- Ел -----

    @Test
    fun country_empty_isAllowed() {
        assertNull(Validator.validateCountry(""))
    }

    @Test
    fun country_tooLong_returnsTooLong() {
        assertEquals(
            ValidationError.TOO_LONG,
            Validator.validateCountry("b".repeat(Validator.COUNTRY_MAX_LENGTH + 1))
        )
    }

    // ----- Ендік -----

    @Test
    fun latitude_typicalValue_returnsNull() {
        assertNull(Validator.validateLatitude("43.25"))
    }

    @Test
    fun latitude_boundaries_areAccepted() {
        assertNull(Validator.validateLatitude("90"))
        assertNull(Validator.validateLatitude("-90"))
    }

    @Test
    fun latitude_justOutsideRange_returnsOutOfRange() {
        assertEquals(ValidationError.OUT_OF_RANGE, Validator.validateLatitude("90.1"))
        assertEquals(ValidationError.OUT_OF_RANGE, Validator.validateLatitude("-90.01"))
    }

    @Test
    fun latitude_commaAsDecimalSeparator_isAccepted() {
        assertNull(Validator.validateLatitude("43,25"))
    }

    @Test
    fun latitude_text_returnsNotANumber() {
        assertEquals(ValidationError.NOT_A_NUMBER, Validator.validateLatitude("abc"))
    }

    @Test
    fun latitude_empty_returnsEmpty() {
        assertEquals(ValidationError.EMPTY, Validator.validateLatitude(""))
    }

    // ----- Бойлық -----

    @Test
    fun longitude_boundaries_areAccepted() {
        assertNull(Validator.validateLongitude("180"))
        assertNull(Validator.validateLongitude("-180"))
    }

    @Test
    fun longitude_outsideRange_returnsOutOfRange() {
        assertEquals(ValidationError.OUT_OF_RANGE, Validator.validateLongitude("181"))
        assertEquals(ValidationError.OUT_OF_RANGE, Validator.validateLongitude("-180.5"))
    }

    // ----- Координатты талдау -----

    @Test
    fun parseCoordinate_trimsSpacesAndParses() {
        assertEquals(12.5, Validator.parseCoordinate(" 12.5 ")!!, 0.0001)
    }

    @Test
    fun parseCoordinate_nanAndInfinity_returnNull() {
        assertNull(Validator.parseCoordinate("NaN"))
        assertNull(Validator.parseCoordinate("Infinity"))
    }

    // ----- Ескертпе -----

    @Test
    fun noteText_valid_returnsNull() {
        assertNull(Validator.validateNoteText("Бүгін жаңбыр жауды"))
    }

    @Test
    fun noteText_empty_returnsEmpty() {
        assertEquals(ValidationError.EMPTY, Validator.validateNoteText("   "))
    }

    @Test
    fun noteText_maxLength_isAccepted() {
        assertNull(Validator.validateNoteText("x".repeat(Validator.NOTE_MAX_LENGTH)))
    }

    @Test
    fun noteText_overMaxLength_returnsTooLong() {
        assertEquals(
            ValidationError.TOO_LONG,
            Validator.validateNoteText("x".repeat(Validator.NOTE_MAX_LENGTH + 1))
        )
    }
}
