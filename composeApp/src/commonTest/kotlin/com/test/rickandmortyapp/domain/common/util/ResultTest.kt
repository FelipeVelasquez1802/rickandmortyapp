package com.test.rickandmortyapp.domain.common.util

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class ResultTest {

    @Test
    fun `success result should have correct properties`() {
        // Given
        val data = "test data"
        val result = Result.success(data)

        // Then
        assertTrue(result.isSuccess)
        assertFalse(result.isError)
        assertFalse(result.isLoading)
        assertEquals(data, result.getOrNull())
        assertEquals(data, result.getOrThrow())
    }

    @Test
    fun `error result should have correct properties`() {
        // Given
        val exception = RuntimeException("test error")
        val result = Result.error(exception)

        // Then
        assertFalse(result.isSuccess)
        assertTrue(result.isError)
        assertFalse(result.isLoading)
        assertNull(result.getOrNull())
    }

    @Test
    fun `loading result should have correct properties`() {
        // Given
        val result = Result.loading()

        // Then
        assertFalse(result.isSuccess)
        assertFalse(result.isError)
        assertTrue(result.isLoading)
        assertNull(result.getOrNull())
    }

    @Test
    fun `onSuccess should be called for success result`() {
        // Given
        val data = "test data"
        val result = Result.success(data)
        var callbackCalled = false

        // When
        result.onSuccess {
            callbackCalled = true
            assertEquals(data, it)
        }

        // Then
        assertTrue(callbackCalled)
    }

    @Test
    fun `onError should be called for error result`() {
        // Given
        val exception = RuntimeException("test error")
        val result = Result.error(exception)
        var callbackCalled = false

        // When
        result.onError {
            callbackCalled = true
            assertEquals(exception, it)
        }

        // Then
        assertTrue(callbackCalled)
    }

    @Test
    fun `safeCall should wrap successful operation`() {
        // When
        val result = safeCall { "success" }

        // Then
        assertTrue(result.isSuccess)
        assertEquals("success", result.getOrNull())
    }

    @Test
    fun `safeCall should wrap failed operation`() {
        // Given
        val exception = RuntimeException("test error")

        // When
        val result = safeCall { throw exception }

        // Then
        assertTrue(result.isError)
        assertNull(result.getOrNull())
    }
}