package org.example.laporkampus

import androidx.compose.ui.window.ComposeUIViewController
import id.ac.itera.laporkampus.App
import org.example.laporkampus.data.DriverFactory

fun MainViewController() = ComposeUIViewController { App(DriverFactory()) }
