package org.example.laporkampus.data

import app.cash.sqldelight.db.SqlDriver

// Modul 7, Langkah 6: setiap platform membuka SQLite dengan driver yang berbeda.
// commonMain hanya berjanji ada kelas DriverFactory dengan fungsi createDriver;
// tiap platform menepatinya lewat actual (Android/Desktop/iOS).
expect class DriverFactory {
    fun createDriver(): SqlDriver
}
