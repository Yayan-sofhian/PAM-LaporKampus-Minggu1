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
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import id.ac.itera.laporkampus.db.LaporKampusDb
import id.ac.itera.laporkampus.nav.RuteAsisten
import id.ac.itera.laporkampus.nav.RuteBeranda
import id.ac.itera.laporkampus.nav.RuteDetail
import id.ac.itera.laporkampus.nav.RuteForm
import id.ac.itera.laporkampus.nav.RuteProfil
import id.ac.itera.laporkampus.nav.TAB
import id.ac.itera.laporkampus.nav.pindahTab
import id.ac.itera.laporkampus.ui.DaftarScreen
import id.ac.itera.laporkampus.ui.DaftarViewModel
import id.ac.itera.laporkampus.ui.DetailViewModel
import id.ac.itera.laporkampus.ui.FormLaporanScreen
import id.ac.itera.laporkampus.ui.FormLaporanViewModel
import id.ac.itera.laporkampus.ui.LayarDetail
import id.ac.itera.laporkampus.ai.AsistenPalsu
import id.ac.itera.laporkampus.ai.AsistenGemini
import id.ac.itera.laporkampus.ui.AsistenScreen
import id.ac.itera.laporkampus.ui.AsistenViewModel
import id.ac.itera.laporkampus.ui.ProfilScreen
import org.example.laporkampus.data.DriverFactory
import org.example.laporkampus.data.LaporanApi
import org.example.laporkampus.data.SumberLaporanOffline
import org.example.laporkampus.data.buatClient

// SEMENTARA (eksperimen Bagian 1, Modul 04 Langkah 1-4):
// true  -> menampilkan layar eksperimen state
// false -> kembali ke aplikasi asli (daftar + form + detail lewat NavHost)
private const val TAMPILKAN_EKSPERIMEN = false

// Modul 05: NavHost adalah "peta" semua rute, dan Scaffold dengan NavigationBar
// jadi menu bawah.
//
// Modul 06: sumber data dibuat satu kali di tingkat aplikasi, lalu diberikan
// ke setiap ViewModel.
//
// Modul 07: database dibuat satu kali di sini, lalu dipakai oleh sumber offline.
// DriverFactory dikirim dari platform (Android butuh Context, desktop/iOS tidak).
@Composable
fun App(driverFactory: DriverFactory) {
    MaterialTheme {
        val db = remember { LaporKampusDb(driverFactory.createDriver()) }
        val sumber = remember {
            SumberLaporanOffline(db, LaporanApi(buatClient()))
        }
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
                        val vm = viewModel { DaftarViewModel(sumber) }
                        DaftarScreen(
                            vm = vm,
                            bukaDetail = { id -> nav.navigate(RuteDetail(id)) },
                            bukaForm = { nav.navigate(RuteForm) }
                        )
                    }

                    composable<RuteDetail> { entry ->
                        val rute: RuteDetail = entry.toRoute()
                        val vm = viewModel { DetailViewModel(rute.id, sumber) }
                        val state by vm.uiState.collectAsState()
                        LayarDetail(state = state, kembali = { nav.popBackStack() })
                    }

                    composable<RuteForm> {
                        val vm = viewModel { FormLaporanViewModel(sumber, db.drafQueries) }
                        FormLaporanScreen(selesai = { nav.popBackStack() }, vm = vm)
                    }

                    // Modul 09: Asisten AI dengan AsistenPalsu atau AsistenGemini
                    composable<RuteAsisten> {
                        val asisten = remember { AsistenPalsu() }
                        val vm = viewModel { AsistenViewModel(asisten) }
                        AsistenScreen(vm = vm)
                    }
                    composable<RuteProfil> {
                        ProfilScreen()
                    }
                }
            }
        }
    }
