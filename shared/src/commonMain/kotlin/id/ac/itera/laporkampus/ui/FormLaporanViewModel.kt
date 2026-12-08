package id.ac.itera.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.ac.itera.laporkampus.db.DrafQueries
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.example.laporkampus.data.Sumber
import org.example.laporkampus.data.pesanUntuk
import org.example.laporkampus.model.Laporan
import org.example.laporkampus.model.StatusLaporan

// Modul 4 (state) + Modul 6 (kirim ke server) + Modul 7 (draf offline).
// _uiState private (hanya ViewModel yang mengubah), uiState publik dan hanya
// bisa dibaca layar. Perubahan memakai update { it.copy(...) }.
@OptIn(FlowPreview::class)
class FormLaporanViewModel(
    private val sumber: Sumber<Laporan>,
    private val q: DrafQueries? = null
) : ViewModel() {

    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState = _uiState.asStateFlow()

    init {
        // Modul 7, Langkah 10: draf lama dibaca dan dikembalikan ke form.
        q?.ambilDraf()?.executeAsOneOrNull()?.let { d ->
            _uiState.update {
                it.copy(judul = d.judul, deskripsi = d.deskripsi, lokasi = d.lokasi)
            }
        }

        // Setiap perubahan disimpan otomatis ke tabel Draf, ditunda 500 ms
        // (debounce) supaya database tidak ditulis di setiap huruf.
        viewModelScope.launch {
            _uiState.debounce(500).collect { s ->
                if (!s.terkirim) {
                    q?.simpanDraf(s.judul, s.deskripsi, s.lokasi)
                }
            }
        }
    }

    fun ubahJudul(teks: String) =
        _uiState.update { it.copy(judul = teks.take(40)) }

    fun ubahDeskripsi(teks: String) =
        _uiState.update { it.copy(deskripsi = teks) }

    fun ubahLokasi(teks: String) =
        _uiState.update { it.copy(lokasi = teks) }

    fun lampirkanFoto(data: ByteArray?) {
        if (data != null) _uiState.update { it.copy(foto = data) }
    }

    // Validasi sebelum kirim. Tombol Kirim sudah dinonaktifkan lewat bisaKirim,
    // tetapi pengaman kedua ini tetap dipertahankan.
    fun kirim() {
        val s = _uiState.value
        if (!s.bisaKirim) return

        viewModelScope.launch {
            _uiState.value = s.copy(sedangMengirim = true, pesan = null)

            _uiState.value = try {
                sumber.kirim(s.keLaporan())
                // Berhasil: draf dihapus, form dikosongkan, terkirim memicu kembali.
                q?.hapusDraf()
                FormLaporanUiState(pesan = "Laporan terkirim", terkirim = true)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                // Gagal: isi form TIDAK dikosongkan dan draf tetap tersimpan.
                s.copy(sedangMengirim = false, pesan = pesanUntuk(e))
            }
        }
    }
}

// Modul 6: mengubah isi form menjadi Laporan. id diisi 0 karena id aslinya
// dibuat oleh server.
@OptIn(kotlin.io.encoding.ExperimentalEncodingApi::class)
fun FormLaporanUiState.keLaporan() = Laporan(
    id = 0,
    judul = judul,
    deskripsi = deskripsi,
    lokasi = lokasi,
    foto = foto?.let { kotlin.io.encoding.Base64.Default.encode(it) },
    status = StatusLaporan.MENUNGGU
)
