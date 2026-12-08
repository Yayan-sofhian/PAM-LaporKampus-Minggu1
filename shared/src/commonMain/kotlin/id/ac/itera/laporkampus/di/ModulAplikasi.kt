package id.ac.itera.laporkampus.di

import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import id.ac.itera.laporkampus.ui.DaftarViewModel
import id.ac.itera.laporkampus.ui.DetailViewModel
import id.ac.itera.laporkampus.ui.FormLaporanViewModel
import id.ac.itera.laporkampus.ui.AsistenViewModel
import id.ac.itera.laporkampus.ai.AsistenLaporan
import id.ac.itera.laporkampus.ai.AsistenPalsu
import org.example.laporkampus.data.LaporanApi
import org.example.laporkampus.data.Sumber
import org.example.laporkampus.data.SumberLaporanOffline
import org.example.laporkampus.data.buatClient
import org.example.laporkampus.model.Laporan

val dataModule = module {
    single { buatClient() }
    single { LaporanApi(get()) }
    single<AsistenLaporan> { AsistenPalsu() }
}

val uiModule = module {
    viewModel { FormLaporanViewModel(get(), get()) }
    viewModel { AsistenViewModel(get()) }
    viewModel { parameters -> DetailViewModel(parameters.get(), get()) }
    viewModel { parameters -> DaftarViewModel(parameters.get()) }
}
