package com.test.rickandmortyapp.data.common.util

import kotlinx.serialization.json.Json

internal val jsonCommon = Json {
    ignoreUnknownKeys = true
    prettyPrint = true
    isLenient = true
}