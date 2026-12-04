package id.ac.itera.laporkampus.nav

import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination

// Modul 05, Langkah 9: pindah tab tanpa menumpuk.
// Tanpa tiga opsi ini, setiap ketukan tab menambah layar ke back stack
// sehingga tombol Kembali harus ditekan berkali-kali.
fun pindahTab(nav: NavController, rute: Any) {
    nav.navigate(rute) {
        popUpTo(nav.graph.findStartDestination().id) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}
