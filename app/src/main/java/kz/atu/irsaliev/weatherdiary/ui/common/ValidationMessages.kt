package kz.atu.irsaliev.weatherdiary.ui.common

import androidx.annotation.StringRes
import kz.atu.irsaliev.weatherdiary.R
import kz.atu.irsaliev.weatherdiary.util.ValidationError

@StringRes
fun ValidationError.messageRes(): Int {
    return when (this) {
        ValidationError.EMPTY -> R.string.error_empty
        ValidationError.TOO_LONG -> R.string.error_too_long
        ValidationError.NOT_A_NUMBER -> R.string.error_not_number
        ValidationError.OUT_OF_RANGE -> R.string.error_out_of_range
    }
}
