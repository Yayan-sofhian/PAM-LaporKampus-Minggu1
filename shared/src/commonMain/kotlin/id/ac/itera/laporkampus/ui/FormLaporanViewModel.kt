package id.ac.itera.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.example.laporkampus.data.PenyimpananLaporan

// Modul 04, Langkah 9: ViewModel dengan StateFlow.
// _uiState private (hanya ViewModel yang boleh mengubah), uiState publik
// dan hanya bisa dibaca layar. Perubahan memakai update { it.copy(...) }
// supaya objek lama tidak diubah langsung.
class FormLaporanViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState = _uiState.asStateFlow()

    fun ubahJudul(teks: String) =
        _uiState.update { it.copy(judul = teks.take(40)) }

    fun ubahDeskripsi(teks: String) =
        _uiState.update { it.copy(deskripsi = teks) }

    fun ubahLokasi(teks: String) =
        _uiState.update { it.copy(lokasi = teks) }

    // Validasi sebelum simpan. Tombol Kirim sudah dinonaktifkan lewat bisaKirim,
    // tetapi pengaman kedua ini tetap kita pertahankan.
    fun kirim() {
        if (!_uiState.value.bisaKirim) return

        viewModelScope.launch {
            _uiState.update { it.copy(sedangMengirim = true) }

            delay(800) // Modul 6: diganti panggilan server

            val state = _uiState.value
            PenyimpananLaporan.tambah(state.judul, state.deskripsi, state.lokasi)

            // Form dikosongkan lagi, dan pesan terkirim ditampilkan.
            _uiState.value = FormLaporanUiState(pesan = "Laporan terkirim")
        }
    }
}
