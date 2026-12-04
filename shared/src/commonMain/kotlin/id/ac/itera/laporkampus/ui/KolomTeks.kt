package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

// Modul 04, Langkah 5: KolomTeks stateless.
// Ia tidak menyimpan teksnya sendiri. Nilai datang dari luar (value),
// dan setiap ketikan dilaporkan lewat onValueChange. Inilah pola
// "state turun, event naik", sehingga satu composable ini bisa dipakai
// untuk semua kolom isian.
@Composable
fun KolomTeks(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    singleLine: Boolean = true
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        singleLine = singleLine,
        modifier = modifier.fillMaxWidth()
    )
}
