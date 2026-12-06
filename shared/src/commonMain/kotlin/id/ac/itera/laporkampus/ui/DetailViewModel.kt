package id.ac.itera.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.example.laporkampus.data.Sumber
import org.example.laporkampus.model.Laporan

// Modul 5, Langkah 7: layar detail punya tiga kemungkinan keadaan.
sealed class DetailUiState {
    data object Memuat : DetailUiState()
    data class Ada(val laporan: Laporan) : DetailUiState()
    data object TidakDitemukan : DetailUiState()
}

// Detail tidak menerima seluruh objek Laporan, hanya id-nya, lalu memuat
// datanya sendiri lewat sumber yang sama dengan daftar (Modul 6). Dengan
// begitu, detail selalu menampilkan versi terbaru dari server tanpa harus
// mengoper objek panjang-panjang lewat rute.
class DetailViewModel(
    private val id: Int,
    private val sumber: Sumber<Laporan>
) : ViewModel() {

    private val _uiState = MutableStateFlow<DetailUiState>(DetailUiState.Memuat)
    val uiState = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            _uiState.value = try {
                DetailUiState.Ada(sumber.ambil(id))
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                // Server menjawab 404, atau internet mati -> dianggap tidak ditemukan.
                DetailUiState.TidakDitemukan
            }
        }
    }
}
