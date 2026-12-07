package id.ac.itera.laporkampus.platform

import androidx.compose.runtime.Composable
import java.awt.FileDialog
import java.awt.Frame
import java.io.File

@Composable
actual fun rememberAmbilFoto(hasil: (ByteArray?) -> Unit): () -> Unit = {
    val dialog = FileDialog(null as Frame?, "Pilih foto bukti", FileDialog.LOAD)
    dialog.isVisible = true
    val berkas = dialog.file?.let { File(dialog.directory, it) }
    hasil(berkas?.readBytes())
}
