package com.test.rickandmortyapp.presentation

import androidx.compose.ui.window.ComposeUIViewController
import com.test.rickandmortyapp.presentation.common.di.initKoin

fun MainViewController() = ComposeUIViewController(
    configure = { initKoin() }
) { App() }