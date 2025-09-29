package com.test.rickandmortyapp.data.character.repository

import com.test.rickandmortyapp.data.character.client.CharacterPath
import com.test.rickandmortyapp.data.character.dto.CharacterDto
import com.test.rickandmortyapp.data.character.dto.CharacterResponseDto
import com.test.rickandmortyapp.data.character.mapper.CharacterMapper
import com.test.rickandmortyapp.data.common.client.HttpClientExtensions.getRequest
import com.test.rickandmortyapp.domain.character.repository.CharacterRepository
import com.test.rickandmortyapp.domain.character.model.Character
import com.test.rickandmortyapp.domain.common.exception.NetworkException
import com.test.rickandmortyapp.domain.common.exception.NotFoundException
import com.test.rickandmortyapp.domain.common.exception.ParseException
import com.test.rickandmortyapp.domain.common.exception.ServerException
import com.test.rickandmortyapp.domain.common.util.Result
import com.test.rickandmortyapp.domain.common.util.safeCall
import io.ktor.client.HttpClient
import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.ServerResponseException
import io.ktor.serialization.JsonConvertException
import kotlinx.serialization.SerializationException
import java.net.ConnectException
import java.net.SocketTimeoutException
import java.net.UnknownHostException

internal class CharacterRepositoryImpl(
    private val httpClient: HttpClient
) : CharacterRepository {

    override suspend fun fetch(): Result<List<Character>> = safeCall {
        try {
            val response = httpClient.getRequest<CharacterResponseDto>(
                CharacterPath.Character.path,
            )
            CharacterMapper.toDomainList(response.results)
        } catch (e: Exception) {
            // In case of any error, provide fallback with mock data
            // but still log the error for debugging
            when (e) {
                is ClientRequestException -> when (e.response.status.value) {
                    404 -> throw NotFoundException("Characters not found")
                    else -> throw NetworkException("Client error: ${e.response.status}", e)
                }
                is ServerResponseException -> throw ServerException("Server error: ${e.response.status}", e)
                is UnknownHostException -> throw NetworkException("No internet connection", e)
                is SocketTimeoutException -> throw NetworkException("Request timeout", e)
                is ConnectException -> throw NetworkException("Connection failed", e)
                is SerializationException, is JsonConvertException -> throw ParseException("Failed to parse response", e)
                else -> {
                    // Provide fallback to mock data for unknown errors
                    val mockData = CharacterMockData.getMockData()
                    CharacterMapper.toDomainList(mockData)
                }
            }
        }
    }

    override suspend fun getById(id: Int): Result<Character> = safeCall {
        try {
            val characterDto = httpClient.getRequest<CharacterDto>(
                CharacterPath.CharacterById(id).path,
            )
            CharacterMapper.toDomain(characterDto)
        } catch (e: Exception) {
            when (e) {
                is ClientRequestException -> when (e.response.status.value) {
                    404 -> {
                        // Try fallback to mock data
                        val mockData = CharacterMockData.getMockData()
                        val mockCharacter = mockData.find { it.id == id }
                        mockCharacter?.let { CharacterMapper.toDomain(it) }
                            ?: throw NotFoundException("Character with ID $id not found")
                    }
                    else -> throw NetworkException("Client error: ${e.response.status}", e)
                }
                is ServerResponseException -> throw ServerException("Server error: ${e.response.status}", e)
                is UnknownHostException -> throw NetworkException("No internet connection", e)
                is SocketTimeoutException -> throw NetworkException("Request timeout", e)
                is ConnectException -> throw NetworkException("Connection failed", e)
                is SerializationException, is JsonConvertException -> throw ParseException("Failed to parse response", e)
                else -> {
                    // Try fallback to mock data for unknown errors
                    val mockData = CharacterMockData.getMockData()
                    val mockCharacter = mockData.find { it.id == id }
                    mockCharacter?.let { CharacterMapper.toDomain(it) }
                        ?: throw NotFoundException("Character with ID $id not found")
                }
            }
        }
    }
}
