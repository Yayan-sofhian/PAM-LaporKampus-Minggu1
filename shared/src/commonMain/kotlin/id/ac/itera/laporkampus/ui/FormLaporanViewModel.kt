package id.ac.itera.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.example.laporkampus.data.Sumber
import org.example.laporkampus.data.pesanUntuk
import org.example.laporkampus.model.Laporan
import org.example.laporkampus.model.StatusLaporan

// Modul 4, Langkah 9 + Modul 6, Langkah 10.
// _uiState private (hanya ViewModel yang boleh mengubah), uiState publik dan
// hanya bisa dibaca layar. Perubahan memakai update { it.copy(...) } supaya
// objek lama tidak diubah langsung.
//
// Modul 6: form akhirnya mengirim ke sumber (server), menggantikan delay(800).
// ViewModel menerima sumber lewat constructor, sama seperti DaftarViewModel.
class FormLaporanViewModel(private val sumber: Sumber<Laporan>) : ViewModel() {

    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState = _uiState.asStateFlow()

    fun ubahJudul(teks: String) =
        _uiState.update { it.copy(judul = teks.take(40)) }

    fun ubahDeskripsi(teks: String) =
        _uiState.update { it.copy(deskripsi = teks) }

    fun ubahLokasi(teks: String) =
        _uiState.update { it.copy(lokasi = teks) }

    // Validasi sebelum kirim. Tombol Kirim sudah dinonaktifkan lewat bisaKirim,
    // tetapi pengaman kedua ini tetap dipertahankan.
    fun kirim() {
        val s = _uiState.value
        if (!s.bisaKirim) return

        viewModelScope.launch {
            _uiState.value = s.copy(sedangMengirim = true, pesan = null)

            _uiState.value = try {
                sumber.kirim(s.keLaporan())
                // Berhasil: form dikosongkan, terkirim = true memicu kembali ke daftar.
                FormLaporanUiState(pesan = "Laporan terkirim", terkirim = true)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                // Gagal: isi form TIDAK dikosongkan, pengguna cukup menekan Kirim
                // lagi tanpa mengetik ulang. pesan dipakai untuk kegagalan (bukan
                // pemicu kembali), karena terkirim tetap false.
                s.copy(sedangMengirim = false, pesan = pesanUntuk(e))
            }
        }
    }
}

// Modul 6: mengubah isi form menjadi Laporan. id diisi 0 karena id aslinya
// dibuat oleh server.
fun FormLaporanUiState.keLaporan() = Laporan(
    id = 0,
    judul = judul,
    deskripsi = deskripsi,
    lokasi = lokasi,
    foto = null,
    status = StatusLaporan.MENUNGGU
)
