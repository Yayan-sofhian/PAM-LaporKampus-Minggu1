package id.ac.itera.laporkampus.di

import id.ac.itera.laporkampus.db.LaporKampusDb
import org.example.laporkampus.data.DriverFactory
import org.example.laporkampus.data.LaporanApi
import org.example.laporkampus.data.Sumber
import org.example.laporkampus.data.SumberLaporanOffline
import org.example.laporkampus.data.buatClient
import org.koin.dsl.module

fun appModule(driverFactory: DriverFactory) = module {
    single { driverFactory }
    single { LaporKampusDb(get<DriverFactory>().createDriver()) }
    single { get<LaporKampusDb>().drafQueries }
    single<Sumber<org.example.laporkampus.model.Laporan>> {
        SumberLaporanOffline(get(), LaporanApi(get()))
    }
}
