package dev.nurhidayat.drago

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Drago",
    ) {
        App()
    }
}