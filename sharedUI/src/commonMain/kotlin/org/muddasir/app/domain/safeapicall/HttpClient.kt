package org.muddasir.app.domain.safeapicall

import io.ktor.client.HttpClient
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.cache.HttpCache
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.request.headers
import io.ktor.http.ContentType
import io.ktor.http.ContentType.Application.Json
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

object HttpClientFactory {
    fun create(httpClient: HttpClientEngine): HttpClient {
        return HttpClient(engine = httpClient) {
            install(ContentNegotiation) {
                json(json = Json { ignoreUnknownKeys = true })
            }
            install(HttpTimeout)
            install(HttpCache)
            defaultRequest {
                headers {
                    append("token", "")
                }
                contentType(ContentType.Application.Json)
            }
        }
    }
}