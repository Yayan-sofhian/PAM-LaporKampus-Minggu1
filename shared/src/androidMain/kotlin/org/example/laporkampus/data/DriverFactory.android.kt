package org.example.laporkampus.data

import android.content.Context
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.android.AndroidSqliteDriver
import id.ac.itera.laporkampus.db.LaporKampusDb

// Driver Android butuh Context, jadi constructor-nya berbeda dari platform lain.
actual class DriverFactory(private val context: Context) {
    actual fun createDriver(): SqlDriver =
        AndroidSqliteDriver(LaporKampusDb.Schema, context, "laporkampus.db")
}
