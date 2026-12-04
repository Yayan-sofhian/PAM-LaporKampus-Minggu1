package id.ac.itera.laporkampus

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import id.ac.itera.laporkampus.nav.RuteAsisten
import id.ac.itera.laporkampus.nav.RuteBeranda
import id.ac.itera.laporkampus.nav.RuteDetail
import id.ac.itera.laporkampus.nav.RuteForm
import id.ac.itera.laporkampus.nav.RuteProfil
import id.ac.itera.laporkampus.nav.TAB
import id.ac.itera.laporkampus.nav.pindahTab
import id.ac.itera.laporkampus.ui.DetailViewModel
import id.ac.itera.laporkampus.ui.FormLaporanScreen
import id.ac.itera.laporkampus.ui.LayarDetail
import id.ac.itera.laporkampus.ui.LayarEksperimenState
import id.ac.itera.laporkampus.ui.LayarSementara
import id.ac.itera.laporkampus.ui.LayarUtama
import org.example.laporkampus.data.PenyimpananLaporan

// SEMENTARA (eksperimen Bagian 1, Modul 04 Langkah 1-4):
// true  -> menampilkan layar eksperimen state
// false -> kembali ke aplikasi asli (daftar + form + detail lewat NavHost)
private const val TAMPILKAN_EKSPERIMEN = false

// Modul 05, Langkah 3 + 9: NavHost adalah "peta" semua rute, dan Scaffold
// dengan NavigationBar jadi menu bawah. Daftar, Detail, dan Form dijembatani
// oleh NavController; layar sendiri tidak kenal NavController, mereka hanya
// menerima lambda (event naik).
@Composable
fun App() {
    MaterialTheme {
        if (TAMPILKAN_EKSPERIMEN) {
            LayarEksperimenState()
        } else {
            val nav = rememberNavController()

            Scaffold(
                bottomBar = {
                    NavigationBar {
                        val entry by nav.currentBackStackEntryAsState()
                        TAB.forEach { tab ->
                            NavigationBarItem(
                                selected = entry?.destination?.hasRoute(tab.rute::class) == true,
                                onClick = { pindahTab(nav, tab.rute) },
                                icon = { Text(tab.ikon) },
                                label = { Text(tab.label) }
                            )
                        }
                    }
                }
            ) { padding ->
                NavHost(
                    navController = nav,
                    startDestination = RuteBeranda,
                    modifier = Modifier.padding(padding)
                ) {
                    composable<RuteBeranda> {
                        val daftar by PenyimpananLaporan.daftar.collectAsState()
                        LayarUtama(
                            semua = daftar,
                            onBuatLaporan = { nav.navigate(RuteForm) },
                            bukaDetail = { id -> nav.navigate(RuteDetail(id)) }
                        )
                    }

                    composable<RuteDetail> { entry ->
                        val rute: RuteDetail = entry.toRoute()
                        val vm = viewModel { DetailViewModel(rute.id) }
                        val state by vm.uiState.collectAsState()
                        LayarDetail(state = state, kembali = { nav.popBackStack() })
                    }

                    composable<RuteForm> {
                        FormLaporanScreen(selesai = { nav.popBackStack() })
                    }

                    // Dua rute sementara, cukup teks, yang penting sambungannya ada.
                    composable<RuteAsisten> {
                        LayarSementara("Asisten AI", kembali = { nav.popBackStack() })
                    }
                    composable<RuteProfil> {
                        LayarSementara("Profil", kembali = { nav.popBackStack() })
                    }
                }
            }
        }
    }
}
