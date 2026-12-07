package id.ac.itera.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import org.example.laporkampus.data.SumberLaporanOffline
import org.example.laporkampus.model.Laporan

// Modul 7, Langkah 9: daftar SELALU dibaca dari database (lewat Flow), bukan
// langsung dari jaringan. Kegagalan jaringan tidak lagi menggantikan daftar;
// ia hanya menjadi pesan kecil di atas daftar.
class DaftarViewModel(private val sumber: SumberLaporanOffline) : ViewModel() {

    val laporan: StateFlow<List<Laporan>> = sumber.pantauSemua()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _pesan = MutableStateFlow<String?>(null)
    val pesan = _pesan.asStateFlow()

    // Segarkan sekali saat ViewModel dibuat (layar dibuka).
    init { segarkan() }

    // Dipanggil juga oleh tombol "Coba lagi". Kalau berhasil pesan jadi null,
    // kalau gagal muncul pesan Offline dan daftar terakhir tetap tampil.
    fun segarkan() {
        viewModelScope.launch {
            _pesan.value = try {
                sumber.segarkan()
                null
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                "Offline. Menampilkan data terakhir."
            }
        }
    }
}
