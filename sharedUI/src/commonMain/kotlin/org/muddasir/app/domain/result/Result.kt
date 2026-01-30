package org.muddasir.app.domain.result

import org.muddasir.app.domain.error.Error

sealed interface Result<out D, out E : Error> {
    data class Success<out D>(val data: D) : Result<D, Nothing>
    data class Error<out E : org.muddasir.app.domain.error.Error>(val error: E) : Result<Nothing, E>
}

