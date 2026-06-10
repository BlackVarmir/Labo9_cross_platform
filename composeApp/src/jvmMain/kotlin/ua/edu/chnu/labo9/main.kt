package ua.edu.chnu.labo9

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import ua.edu.chnu.labo9.di.initKoin
import ua.edu.chnu.labo9.ui.root.AppScaffold

fun main() {
    // Desktop/JVM entry point: start Koin before the UI is created.
    initKoin()

    application {
        Window(
            onCloseRequest = ::exitApplication,
            title = "labo9 Cross Platform",
        ) {
            AppScaffold()
        }
    }
}
