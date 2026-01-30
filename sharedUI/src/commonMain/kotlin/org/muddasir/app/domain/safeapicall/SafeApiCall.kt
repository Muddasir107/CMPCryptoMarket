package org.muddasir.app.domain.safeapicall

import io.ktor.client.call.body
import io.ktor.client.network.sockets.SocketTimeoutException
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.readRawBytes
import io.ktor.http.cio.Response
import io.ktor.util.network.UnresolvedAddressException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import org.muddasir.app.domain.error.DataError
import org.muddasir.app.domain.result.Result
import kotlin.coroutines.coroutineContext

suspend inline fun <reified T> safeCall(
    execute: () -> HttpResponse
): Result<T, DataError> {
    val response = try {
        execute()
    } catch (e: SocketTimeoutException) {
        return Result.Error(DataError.RemoteError.REQUEST_TIME_OUT)
    } catch (e: UnresolvedAddressException) {
        return Result.Error(DataError.LocalError.NO_INTERNET)
    } catch (e: Exception) {
        currentCoroutineContext().ensureActive()
        return Result.Error(DataError.RemoteError.SOMETHING_WENT_WRONG_WITH_SERVER)
    }

    return responseToResult(response)
}

suspend inline fun <reified T> responseToResult(response: HttpResponse): Result<T, DataError> {
    return when (response.status.value) {
        in 200..299 ->
            try {
                Result.Success(response.readRawBytes())
            } catch (e: Exception) {
                Result.Error(DataError.RemoteError.REQUEST_TIME_OUT)
            }

        in 400..499 -> {
            return Result.Error(DataError.RemoteError.SERVER_NOT_FOUND)
        }

        in 500..599 -> {
            return Result.Error(DataError.RemoteError.INTERNAL_SERVER_ERROR)
        }

        else -> {
            return Result.Error(DataError.RemoteError.SOMETHING_WENT_WRONG_WITH_SERVER)
        }
    } as Result<T, DataError>

}