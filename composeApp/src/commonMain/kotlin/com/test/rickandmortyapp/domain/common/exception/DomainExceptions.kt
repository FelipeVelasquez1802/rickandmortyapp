package com.test.rickandmortyapp.domain.common.exception

/**
 * Base class for all domain-specific exceptions
 */
abstract class DomainException(message: String, cause: Throwable? = null) : Exception(message, cause)

/**
 * Thrown when a network operation fails
 */
class NetworkException(message: String, cause: Throwable? = null) : DomainException(message, cause)

/**
 * Thrown when data parsing fails
 */
class ParseException(message: String, cause: Throwable? = null) : DomainException(message, cause)

/**
 * Thrown when a requested resource is not found
 */
class NotFoundException(message: String, cause: Throwable? = null) : DomainException(message, cause)

/**
 * Thrown when server returns an error
 */
class ServerException(message: String, cause: Throwable? = null) : DomainException(message, cause)

/**
 * Thrown when cache operation fails
 */
class CacheException(message: String, cause: Throwable? = null) : DomainException(message, cause)