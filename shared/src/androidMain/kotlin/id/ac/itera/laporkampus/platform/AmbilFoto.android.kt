package id.ac.itera.laporkampus.platform

import android.Manifest
import android.graphics.Bitmap
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import java.io.ByteArrayOutputStream

@Composable
actual fun rememberAmbilFoto(hasil: (ByteArray?) -> Unit): () -> Unit {
    val kamera = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicturePreview()
    ) { bitmap ->
        hasil(bitmap?.let { b ->
            val keluar = ByteArrayOutputStream()
            b.compress(Bitmap.CompressFormat.JPEG, 85, keluar)
            keluar.toByteArray()
        })
    }
    val izin = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { boleh ->
        if (boleh) kamera.launch(null) else hasil(null)
    }
    return { izin.launch(Manifest.permission.CAMERA) }
}
