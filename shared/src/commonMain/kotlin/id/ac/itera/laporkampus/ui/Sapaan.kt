package id.ac.itera.laporkampus.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

// Composable di commonMain: dipakai bersama Android, desktop, dan iOS.
@Composable
fun SapaanPelapor(nama: String, modifier: Modifier = Modifier) {
    Text(
        text = "Halo, $nama! Selamat datang di LaporKampus.",
        style = MaterialTheme.typography.bodyLarge,
        modifier = modifier
    )
}
