package id.ac.itera.laporkampus.platform

import androidx.compose.runtime.Composable

@Composable
actual fun rememberAmbilFoto(hasil: (ByteArray?) -> Unit): () -> Unit = {
    // iOS stub untuk kompilasi multiplatform
    hasil(null)
}
