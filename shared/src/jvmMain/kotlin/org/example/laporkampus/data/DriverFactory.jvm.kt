package org.example.laporkampus.data

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import id.ac.itera.laporkampus.db.LaporKampusDb
import java.util.Properties

// Desktop memakai driver JDBC dengan berkas supaya data bertahan setelah
// aplikasi ditutup. Schema diberikan lewat constructor agar tabel dibuat
// otomatis saat pertama kali (dan tidak error "table already exists").
actual class DriverFactory {
    actual fun createDriver(): SqlDriver =
        JdbcSqliteDriver("jdbc:sqlite:laporkampus.db", Properties(), LaporKampusDb.Schema)
}
