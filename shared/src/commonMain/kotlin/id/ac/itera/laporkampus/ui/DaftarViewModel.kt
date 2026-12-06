package id.ac.itera.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.example.laporkampus.data.Sumber
import org.example.laporkampus.data.pesanUntuk
import org.example.laporkampus.model.Laporan

// Modul 6, Langkah 10: ViewModel yang memuat daftar dari sumber (server).
// muat() dipanggil sekali di blok init (saat ViewModel dibuat), lalu dipanggil
// lagi oleh tombol "Coba lagi". Setiap kali dipanggil, keadaan kembali ke Memuat
// dulu, sehingga pengguna tahu tombolnya bekerja.
class DaftarViewModel(private val sumber: Sumber<Laporan>) : ViewModel() {

    private val _uiState = MutableStateFlow<DaftarUiState>(DaftarUiState.Memuat)
    val uiState = _uiState.asStateFlow()

    init { muat() }

    fun muat() {
        viewModelScope.launch {
            _uiState.value = DaftarUiState.Memuat
            _uiState.value = try {
                DaftarUiState.Berhasil(sumber.semua())
            } catch (e: CancellationException) {
                // Pembatalan coroutine tetap dilempar ulang (Modul 2),
                // supaya tidak tertelan catch di bawah.
                throw e
            } catch (e: Exception) {
                DaftarUiState.Gagal(pesanUntuk(e))
            }
        }
    }
}
