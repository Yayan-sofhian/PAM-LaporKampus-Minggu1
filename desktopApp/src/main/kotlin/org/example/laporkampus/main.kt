package id.ac.itera.laporkampus

import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import org.example.laporkampus.data.DriverFactory

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "LaporKampus",
        // Ukuran seperti layar ponsel supaya tampilan Desktop mirip Android
        // dan mudah dibandingkan dengan tangkapan layar sebelumnya.
        state = rememberWindowState(size = DpSize(420.dp, 880.dp))
    ) {
        // Modul 7: di desktop, DriverFactory tidak butuh Context.
        App(DriverFactory())
    }
}
