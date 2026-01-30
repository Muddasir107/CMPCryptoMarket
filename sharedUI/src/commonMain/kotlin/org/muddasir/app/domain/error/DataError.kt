package org.muddasir.app.domain.error

sealed interface DataError : Error {
    enum class RemoteError : DataError {
        REQUEST_TIME_OUT,
        INTERNAL_SERVER_ERROR,
        SERVER_NOT_FOUND,
        SOMETHING_WENT_WRONG_WITH_SERVER
    }

    enum class LocalError : DataError {
        DISK_GOT_FULL,
        NO_INTERNET,
        DEVICE_ERROR
    }
}
