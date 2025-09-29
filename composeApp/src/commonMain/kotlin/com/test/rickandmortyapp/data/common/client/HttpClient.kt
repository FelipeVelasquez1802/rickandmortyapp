package com.test.rickandmortyapp.data.common.client

import com.test.rickandmortyapp.data.common.util.jsonCommon
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.DefaultRequest
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.DEFAULT
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.parameter
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.serialization.kotlinx.json.json

internal object HttpClientFactory {

    private const val BASE_URL = "https://rickandmortyapi.com/api/"
    private const val TIMEOUT_MILLIS = 60_000L

    fun create(): HttpClient {
        return HttpClient {
            // Content negotiation for JSON serialization
            install(ContentNegotiation) {
                json(jsonCommon)
            }

            // Logging configuration
            install(Logging) {
                level = LogLevel.INFO
                logger = Logger.DEFAULT
            }

            // Default request configuration
            install(DefaultRequest) {
                url(BASE_URL)
                header(HttpHeaders.ContentType, ContentType.Application.Json)
                header(HttpHeaders.UserAgent, "RickAndMortyApp/1.0")
            }
        }
    }
}

internal object HttpClientExtensions {

    suspend inline fun <reified T> HttpClient.getRequest(
        endpoint: String, parameters: Map<String, Any> = emptyMap()
    ): T {
        return this.get(endpoint) {
            parameters.forEach { (key, value) ->
                parameter(key, value)
            }
        }.body()
    }
}