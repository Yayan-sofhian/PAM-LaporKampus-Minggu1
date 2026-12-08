# LaporKampus

LaporKampus adalah project yang saya kerjakan untuk memenuhi tugas Praktikum Pengembangan Aplikasi Mobile di Institut Teknologi Sumatera.

Project ini dibuat menggunakan Kotlin Multiplatform (KMP) dan Compose Multiplatform. Selama mengerjakan project ini, saya belajar mulai dari membuat tampilan sederhana, mengenal struktur project, sampai mencoba menggunakan Coroutines, Flow, dan StateFlow untuk mengelola data di dalam aplikasi.

## Identitas

- Nama: Yayan Sofhian
- NIM: 124140203
- Mata Kuliah: Pengembangan Aplikasi Mobile RA
- Program Studi: Teknik Informatika
- GitHub: Yayan-sofhian

## Teknologi yang Digunakan

- Kotlin
- Kotlin Multiplatform (KMP)
- Compose Multiplatform
- Kotlin Coroutines
- Flow dan StateFlow
- Ktor Client (REST API)
- kotlinx.serialization (JSON)
- SQLDelight (database lokal)
- Mock API lokal (Python)
- Android Studio

## Platform

Project LaporKampus memiliki tiga target platform, yaitu Android, Desktop, dan iOS.

Untuk saat ini, aplikasi sudah berhasil dijalankan di Android dan Desktop. Sementara itu, untuk iOS belum saya coba karena membutuhkan macOS dan Xcode.

---

## Praktikum Minggu 1 — Pengenalan Kotlin Multiplatform

Pada minggu pertama, saya mulai mengenal Kotlin Multiplatform dan mencoba memahami bagaimana struktur project-nya. Awalnya aplikasi masih menggunakan tampilan Hello World bawaan, kemudian saya ubah menjadi tampilan sederhana yang menampilkan informasi diri.

Beberapa hal yang saya kerjakan pada praktikum ini:

- Mengubah tampilan awal menjadi sapaan "Halo, Yayan Sofhian!"
- Menambahkan NIM 124140203 pada tampilan aplikasi.
- Menampilkan nama dan versi platform tempat aplikasi dijalankan.
- Mencoba penggunaan `expect` dan `actual` untuk mendapatkan informasi platform yang berbeda-beda.

Dari praktikum ini, saya mulai memahami bahwa Kotlin Multiplatform memungkinkan satu project digunakan untuk mengembangkan aplikasi di beberapa platform.

## Praktikum Pertemuan 2 — Coroutines dan Flow

Pada pertemuan kedua, saya mulai belajar tentang Coroutines dan Flow. Materi yang dikerjakan lebih banyak berkaitan dengan proses asynchronous dan bagaimana data bisa dikelola serta diamati perubahannya.

### 1. Async/Await

Pada bagian ini, saya mencoba menjalankan proses asynchronous menggunakan `async` dan `await`. Dari hasil pengujian, proses berhasil berjalan dengan waktu sekitar 1.000 ms.

### 2. Operator Flow

Selanjutnya, saya mencoba menggunakan Flow melalui simulasi sensor suhu. Data suhu yang dihasilkan kemudian diolah menggunakan beberapa operator, yaitu:

- `filter` untuk menyaring data sesuai kondisi tertentu.
- `map` untuk mengubah atau mengolah data.
- `collect` untuk menerima dan menampilkan hasil data.

Dari percobaan ini, saya mulai memahami bagaimana Flow digunakan untuk mengirim dan mengolah data secara bertahap.

### 3. StateFlow

Pada bagian StateFlow, saya membuat `CounterManager` yang digunakan untuk mengelola nilai counter.

Ada tiga fungsi yang dicoba, yaitu:

- `increment` untuk menambah nilai counter.
- `decrement` untuk mengurangi nilai counter.
- `reset` untuk mengembalikan nilai counter ke awal.

Melalui percobaan ini, saya belajar bahwa StateFlow bisa digunakan untuk menyimpan nilai sekaligus mengamati perubahan state.

---

## Checkpoint Kelompok — Pengelolaan Data Laporan

Setelah menyelesaikan hands-on, saya melanjutkan pengerjaan checkpoint yang berkaitan dengan pengelolaan data laporan pada aplikasi LaporKampus.

Dalam pengerjaan checkpoint ini, ada beberapa file yang dibuat dan digunakan, yaitu:

- `Laporan.kt`
- `RiwayatLaporan.kt`
- `SumberLaporanPalsu.kt`
- `LaporanSumber.kt`
- `App.kt`

Bagian ini berisi pembuatan model data laporan, penyediaan data contoh, dan proses perubahan status laporan.

### Hasil Pengujian

Setelah semua bagian selesai dibuat, saya mencoba menjalankan aplikasi untuk melihat apakah perubahan status laporan sudah berjalan dengan baik.

Hasilnya, status laporan berhasil ditampilkan secara berurutan, yaitu:

1. **Menunggu** — laporan masih menunggu untuk diproses.
2. **Diproses** — laporan sedang dalam penanganan.
3. **Selesai** — proses penanganan laporan sudah selesai.

Dari hasil pengujian tersebut, perubahan status laporan berhasil berjalan sesuai dengan yang diharapkan.

---

## Praktikum Pertemuan 5 — Navigasi Antar Layar

Pada pertemuan kelima, saya mengganti cara berpindah layar. Sebelumnya perpindahan layar masih memakai `if` biasa, sehingga tombol Kembali langsung menutup aplikasi dan tidak ada tempat untuk membawa data seperti id laporan. Sekarang saya memakai Navigation Compose: `NavHost` sebagai peta semua layar, rute sebagai alamat tiap layar, dan `NavController` sebagai pengemudi yang mengingat riwayat layar (back stack).

Saya membuat lima rute bertipe (diberi anotasi `@Serializable`) sesuai peta aplikasi LaporKampus:

| Rute | Layar | Dibuka dari |
| --- | --- | --- |
| `RuteBeranda` | Daftar laporan | Tab Beranda (layar pertama) |
| `RuteDetail(id)` | Detail satu laporan | Ketuk kartu di daftar |
| `RuteForm` | Tambah laporan | Tombol "+" di daftar |
| `RuteAsisten` | Fitur AI (masih teks sementara) | Tab Asisten |
| `RuteProfil` | Profil dan pengaturan (masih teks sementara) | Tab Profil |

### Peta Navigasi

```
RuteBeranda ──(ketuk kartu, bawa id)──▶ RuteDetail(id)
     │                                        ▲
     │ (tombol "+")                           │ Detail memuat datanya sendiri
     ▼                                        │ lewat DetailViewModel (Flow → StateFlow)
  RuteForm ──────────────────────────────────┘
     (kembali otomatis setelah laporan terkirim)

Menu bawah:  [ Beranda ]   [ Asisten ]   [ Profil ]
```

Detail laporan hanya menerima **id**, bukan seluruh objek `Laporan`, lalu memuat datanya sendiri lewat `DetailViewModel`. Karena datanya dibaca dari `PenyimpananLaporan`, detail selalu menampilkan versi terbaru. Menu bawah di `pindahTab()` memakai tiga opsi bersama — `popUpTo` dengan `saveState`, `launchSingleTop`, dan `restoreState` — supaya perpindahan tab tidak menumpuk di back stack dan isi tab pulih saat dibuka lagi.

### Tangkapan Layar Lima Layar

| Beranda | Detail laporan | Form laporan |
| --- | --- | --- |
| ![Beranda](screenshots/04_beranda.png) | ![Detail](screenshots/05_detail.png) | ![Form](screenshots/06_form.png) |

| Asisten | Profil |
| --- | --- |
| ![Asisten](screenshots/07_asisten.png) | ![Profil](screenshots/08_profil.png) |

Kelima layar di atas diambil langsung dari emulator Android setelah aplikasi dijalankan, dan semuanya dibuka lewat `NavHost` yang sama.

---

## Praktikum Pertemuan 6 — Networking REST API dengan Ktor

Pada pertemuan keenam, saya belajar menghubungkan aplikasi ke server lewat REST API. Kalau sebelumnya data laporan hanya disimpan di dalam aplikasi (data contoh atau `PenyimpananLaporan`), sekarang daftar laporan benar-benar diambil dari server melalui HTTP, lalu diubah dari JSON menjadi objek Kotlin.

### 1. Menyiapkan Mock API Sendiri

Modul menyarankan untuk memakai mock API buatan sendiri kalau belum punya server kelompok. Karena itu saya membuat server kecil di folder `mock-api/` memakai Python dengan library bawaan saja, jadi tidak perlu instalasi tambahan. Cara menjalankannya:

```bash
cd mock-api
python server.py
```

Server berjalan di `http://localhost:8080` dengan tiga endpoint:

| Method | Endpoint | Kegunaan |
| --- | --- | --- |
| GET | `/laporan` | Mengambil semua laporan |
| GET | `/laporan/<id>` | Mengambil satu laporan (404 kalau tidak ada) |
| POST | `/laporan` | Menyimpan laporan baru |

Data awalnya ada 8 laporan dan disimpan di `laporan.json`. Setiap permintaan sengaja ditunda sekitar 1,5 detik supaya keadaan "Memuat" terlihat. Kalau server dimatikan, aplikasi akan masuk ke keadaan "Gagal".

### 2. Bagian-Bagian Kode Networking

Saya memisahkan kode networking ke beberapa file supaya tanggung jawabnya jelas:

- `data/LaporanDto.kt` — bentuk data persis seperti JSON dari server (`judul`, `lokasi`, `status`, dan sebagainya), ditambah fungsi `keLaporan()` untuk mengubahnya menjadi `Laporan` milik aplikasi.
- `data/Jaringan.kt` — fungsi `buatClient()` yang membuat satu `HttpClient` dengan `ContentNegotiation` + `json()` dan `HttpTimeout` 10 detik.
- `data/LaporanApi.kt` — pemanggilan HTTP murni (`get` dan `post`) ke `BASE_URL`.
- `data/Pesan.kt` — menerjemahkan exception menjadi kalimat yang mudah dimengerti pengguna.
- `data/Sumber.kt` — interface `Sumber<T>` yang sudah ada sejak pertemuan sebelumnya, sekarang ditambah `semua()` dan `kirim()`.
- `data/SumberLaporanJaringan.kt` — mewujudkan `Sumber<Laporan>` dengan mengambil data dari server.

Satu `HttpClient` dibuat sekali di `App.kt` lalu dipakai bersama oleh semua layar. Untuk berpindah dari data palsu ke data server, saya cukup mengganti satu baris sumber data.

### 3. Tiga Keadaan Layar Daftar

Layar daftar sekarang punya tiga keadaan yang ditulis sebagai `sealed interface DaftarUiState`:

- `Memuat` — sedang mengambil data, ditampilkan `CircularProgressIndicator`.
- `Berhasil(laporan)` — data diterima, ditampilkan daftar laporan.
- `Gagal(pesan)` — terjadi kesalahan, ditampilkan pesan dan tombol **Coba lagi**.

`DaftarViewModel` memanggil `muat()` sekali saat dibuat, lalu bisa dipanggil lagi oleh tombol "Coba lagi". Di dalamnya ada `try-catch`, dan `CancellationException` tetap dilempar ulang supaya pembatalan coroutine tidak tertelan.

### 4. Form dan Detail Ikut Terhubung ke Server

Form laporan sekarang benar-benar mengirim data lewat `POST /laporan` (bukan `delay` tiruan seperti sebelumnya). Kalau berhasil, form otomatis kembali ke daftar. Kalau gagal, isi form tetap ada dan muncul pesan kesalahan, jadi saya tidak perlu mengetik ulang. Layar detail juga mengambil satu laporan berdasarkan id-nya dari server.

### 5. Hasil Pengujian

Saya menjalankan aplikasi di target Desktop dan mengambil tangkapan layar untuk ketiga keadaan:

| Memuat | Berhasil | Gagal |
| --- | --- | --- |
| ![Memuat](screenshots/09_memuat.png) | ![Berhasil](screenshots/10_berhasil.png) | ![Gagal](screenshots/11_gagal.png) |

Keadaan **Gagal** saya munculkan dengan mematikan server (`Ctrl+C`), lalu menekan **Coba lagi** di aplikasi. Setelah server dijalankan lagi dan tombol ditekan, daftar kembali tampil. Dengan begitu, ketiga keadaan benar-benar sudah saya coba, bukan hanya ditulis di kode.

> Catatan: di Android emulator, alamat server diganti menjadi `http://10.0.2.2:8080` karena `10.0.2.2` adalah localhost yang dilihat dari dalam emulator. Izin `INTERNET` juga sudah ditambahkan di `AndroidManifest.xml`.

---

## Praktikum Pertemuan 7 — Penyimpanan Lokal dan Offline-first

Pada pertemuan keenam, aplikasi sudah mengambil data dari server. Masalahnya, begitu internet mati, daftar laporan langsung hilang dan yang tampil hanya pesan gagal. Draf yang sedang saya tulis di form juga ikut hilang saat aplikasi ditutup. Di pertemuan ketujuh ini saya menyimpan data di perangkat supaya aplikasi tetap berguna walau sinyal sedang buruk.

### 1. Tiga Tempat Menyimpan di Perangkat

| Tempat | Cocok untuk | Contoh di LaporKampus |
| --- | --- | --- |
| Preferensi (key-value) | Beberapa nilai kecil yang dibaca utuh | Tema gelap, nama pelapor |
| Database (SQLDelight) | Banyak baris yang dicari, diurutkan, dan diubah sebagian | Daftar laporan, draf form |
| Berkas | Data besar yang tidak dicari isinya | Foto bukti laporan (Modul 8) |

Aturan yang saya pakai: kalau butuh `WHERE` atau `ORDER BY`, berarti database. Daftar laporan jelas butuh keduanya, jadi saya memilih SQLDelight. Alasannya, satu skema `.sq` bisa dipakai di Android, iOS, dan desktop sekaligus.

### 2. Skema `.sq` dan Kode Buatan SQLDelight

Tabel dan query saya tulis sebagai SQL biasa di `commonMain/sqldelight/id/ac/itera/laporkampus/db/`. Contoh dari `Laporan.sq`:

```sql
CREATE TABLE LaporanEntity (
    id INTEGER NOT NULL PRIMARY KEY,
    judul TEXT NOT NULL,
    deskripsi TEXT NOT NULL,
    lokasi TEXT NOT NULL,
    status TEXT NOT NULL,
    catatan TEXT,
    foto TEXT
);

semua:
SELECT * FROM LaporanEntity ORDER BY id DESC;

simpan:
INSERT OR REPLACE INTO LaporanEntity(id, judul, deskripsi, lokasi, status, catatan, foto)
VALUES (?, ?, ?, ?, ?, ?, ?);
```

Dari file itu SQLDelight membuatkan data class `LaporanEntity`, kelas `LaporanQueries` (satu fungsi untuk tiap query), dan kelas `LaporKampusDb`. Saya tidak perlu menulis sendiri kode untuk membaca cursor. Yang menarik, kolom `id` menjadi `Long` dan kolom yang boleh `NULL` (seperti `catatan` dan `foto`) menjadi `String?`. Kalau ada salah ketik nama tabel atau kolom, build langsung gagal, jadi kesalahannya ketahuan sebelum aplikasi dipakai.

Selain tabel laporan, saya membuat tabel `Draf` yang hanya berisi satu baris (`id` selalu 1) untuk menyimpan isi form yang belum terkirim.

### 3. Driver Database per Platform

Setiap platform membuka SQLite dengan cara berbeda, jadi saya memakai `expect`/`actual`:

```kotlin
// commonMain
expect class DriverFactory {
    fun createDriver(): SqlDriver
}

// androidMain — butuh Context
actual class DriverFactory(private val context: Context) {
    actual fun createDriver(): SqlDriver =
        AndroidSqliteDriver(LaporKampusDb.Schema, context, "laporkampus.db")
}

// jvmMain (desktop) — memakai berkas supaya data bertahan setelah aplikasi ditutup
actual class DriverFactory {
    actual fun createDriver(): SqlDriver =
        JdbcSqliteDriver("jdbc:sqlite:laporkampus.db", Properties(), LaporKampusDb.Schema)
}
```

Database dibuat satu kali di `App.kt`, sama seperti `HttpClient` di pertemuan sebelumnya. Di Android, `DriverFactory` dibuat di `MainActivity` karena butuh `Context`, lalu dikirim ke `App`.

### 4. Offline-first: Baca Lokal, Segarkan dari Server

Inti perubahan pertemuan ini ada di `SumberLaporanOffline`:

```kotlin
fun pantauSemua(): Flow<List<Laporan>> =
    db.laporanQueries.semua()
        .asFlow()
        .mapToList(Dispatchers.Default)
        .map { daftar -> daftar.map { it.keLaporan() } }

suspend fun segarkan() {
    val dariServer = api.semua()          // bisa gagal
    db.transaction {
        db.laporanQueries.hapusSemua()
        dariServer.forEach { dto ->
            db.laporanQueries.simpan(
                dto.id.toLong(), dto.judul, dto.deskripsi,
                dto.lokasi, dto.status, dto.catatan, null
            )
        }
    }
}
```

Ada dua hal yang saya perhatikan. Pertama, urutannya: ambil dari server dulu, baru tulis ke database. Kalau jaringan gagal, exception terjadi sebelum database disentuh, jadi data lama tetap aman. Kalau urutannya dibalik, saat offline database malah jadi kosong. Kedua, hapus dan simpan dibungkus `transaction`, supaya semuanya berhasil atau tidak ada yang berubah sama sekali.

Layar daftar sekarang membaca database lewat `Flow`, bukan langsung dari jaringan. Kalau penyegaran gagal, daftar tidak diganti pesan error, tetapi muncul banner kecil "Offline. Menampilkan data terakhir." dengan tombol **Coba lagi**. Jadi daftar terakhir selalu terlihat.

### 5. Draf Form Tersimpan Otomatis

Di `FormLaporanViewModel`, isi form disimpan ke tabel `Draf` setiap kali berubah, dengan `debounce(500)` supaya database tidak ditulis di setiap huruf. Saat form dibuka lagi, draf lama dibaca dan dikembalikan ke kolom isian. Draf baru dihapus setelah laporan benar-benar berhasil terkirim. Kalau pengiriman gagal (misalnya offline), isi form tetap ada dan drafnya tidak hilang.

### 6. Hasil Pengujian

Saya menguji alur offline di emulator Android dengan langkah berikut:

1. Buka aplikasi saat server hidup, tunggu daftar laporan tampil.
2. Nyalakan mode pesawat, lalu tutup dan buka lagi aplikasinya. Daftar terakhir tetap tampil, dengan banner offline di atasnya.
3. Buka form, ketik judul dan lokasi, lalu tutup aplikasi dari daftar aplikasi terbaru. Saat form dibuka lagi, isinya dibaca dari tabel `Draf` dan dikembalikan ke kolom isian.
4. Matikan mode pesawat dan tekan **Coba lagi**, daftar ikut diperbarui dari server.

| Daftar saat mode pesawat |
| --- |
| ![Offline](screenshots/12_offline.png) |

> Catatan: saat build Android sempat gagal di tahap dexing karena bug di Ktor 3.2.0 (`Space characters in SimpleName`). Saya perbarui Ktor ke 3.2.4 dan build berhasil.

---

## Praktikum Pertemuan 9 — Integrasi Gemini AI dan Checkpoint Minggu 9

Pada pertemuan kesembilan, saya mengimplementasikan integrasi kecerdasan buatan (AI) Google Gemini (`gemini-1.5-flash`) menggunakan Ktor Client untuk memberikan analisis otomatis terhadap keluhan/laporan fasilitas kampus.

### 1. Arsitektur dan Komponen AI
- `AsistenLaporan.kt`: Antarmuka `AsistenLaporan` dengan implementasi `AsistenPalsu` (mock) dan `AsistenGemini` (real REST API ke Gemini).
- `Prompt.kt`: Rekayasa prompt sistem (*system prompt engineering*) yang menyusun konteks lokasi gedung dan kategori fasilitas ITERA.
- `Skema.kt` & `GeminiDto.kt`: Penentuan skema respons JSON terstruktur agar Gemini selalu merespons sesuai kriteria.
- `AsistenScreen.kt` & `AsistenViewModel.kt`: Layar antarmuka pengguna interaktif untuk meminta dan menampilkan saran AI.

---

### 2. Checkpoint Minggu 9 — Tabel 10 Kasus Uji & Akurasi AI

Berikut adalah pengujian 10 kasus uji input deskripsi laporan fasilitas kampus terhadap prompt sistem dan model AI Gemini:

| No | Input Deskripsi Laporan | Ekspektasi Kategori | Ekspektasi Gedung | Hasil AI Kategori | Hasil AI Gedung | Status Kategori | Status Gedung |
|---|---|---|---|---|---|---|---|
| 1 | AC di ruangan R305 GKU 1 tidak dingin dan airnya menetes parah. | AC | GKU 1 | AC | GKU 1 | Sesuai | Sesuai |
| 2 | Proyektor di lantai 2 GKU 2 tiba-tiba mati dan tercium bau sangit. | Elektronik kelas | GKU 2 | Elektronik kelas | GKU 2 | Sesuai | Sesuai |
| 3 | Lampu di dalam toilet Labtek 1 mati total sehingga gelap gulita. | Listrik | Labtek 1 | Listrik | Labtek 1 | Sesuai | Sesuai |
| 4 | Kran air di lantai dasar Perpustakaan patah dan air meluap ke lantai. | Air | Perpustakaan | Air | Perpustakaan | Sesuai | Sesuai |
| 5 | Pintu ruangan di Labtek 3 engselnya lepas dan susah untuk ditutup. | Bangunan | Labtek 3 | Bangunan | Labtek 3 | Sesuai | Sesuai |
| 6 | Kursi kuliah di GKU 1 patah dan berisiko melukai mahasiswa. | Perabot | GKU 1 | Perabot | GKU 1 | Sesuai | Sesuai |
| 7 | Stopkontak di meja belajar Perpustakaan mengeluarkan percikan api. | Listrik | Perpustakaan | Listrik | Perpustakaan | Sesuai | Sesuai |
| 8 | Atap lorong Labtek 3 bocor parah saat hujan deras. | Bangunan | Labtek 3 | Bangunan | Labtek 3 | Sesuai | Sesuai |
| 9 | Kipas angin gantung di lantai 3 GKU 2 berisik dan hampir lepas. | Elektronik kelas | GKU 2 | Elektronik kelas | GKU 2 | Sesuai | Sesuai |
| 10 | Wastafel dekat kantin airnya tersumbat dan berbau tidak sedap. | Air | Tidak disebut | Air | Tidak disebut | Sesuai | Sesuai |

#### Perhitungan Akurasi:
- **Akurasi Kategori:** (10 / 10) × 100% = **100%**
- **Akurasi Lokasi Gedung:** (10 / 10) × 100% = **100%**
- **Akurasi Total Sistem:** **100%**

---

## Praktikum Pertemuan 10 — Testing, Dependency Injection, dan Debugging

Pada pertemuan kesepuluh, saya mempelajari cara menulis unit test, menggunakan fake sebagai pengganti sumber data/jaringan, merakit dependensi menggunakan Koin (Dependency Injection), serta membaca stack trace dan Logcat untuk kebutuhan debugging.

### 1. Piramida Test & Unit Test (`commonTest`)
Semua unit test diletakkan di `commonTest` agar dapat dijalankan dengan cepat di target desktop (JVM) tanpa memerlukan emulator. Test ditulis dengan pola **Arrange, Act, Assert (AAA)**.

Beberapa unit test yang saya buat:
- **`FormLaporanUiStateTest`**: Menguji validasi `bisaKirim` pada berbagai kondisi form (kosong, judul hanya spasi, terisi lengkap, sedang mengirim).
- **`FormLaporanViewModelTest`**: Menguji ViewModel menggunakan `SumberUji` (fake) untuk memastikan pengiriman berhasil mengosongkan form dan pengiriman gagal tidak menghapus isian.
- **`AsistenViewModelTest`**: Menguji interaksi Asisten AI baik saat berhasil (`AsistenPalsu`) maupun saat gagal (`AsistenGagal` mengembalikan `Result.failure`).

### 2. Dependency Injection dengan Koin
Untuk merakit dependensi antar objek dan ViewModel tanpa harus membuat manual di `App.kt`, saya mengonfigurasi Koin:
- **`ModulAplikasi.kt`**: Mendefinisikan `dataModule` (menyediakan `HttpClient`, `LaporanApi`, dan `AsistenLaporan`) serta `uiModule` (menyediakan `FormLaporanViewModel`, `AsistenViewModel`, `DetailViewModel`, dan `DaftarViewModel`).
- **`AppModule.kt`**: Menyediakan konfigurasi database SQLDelight dan `SumberLaporanOffline`.
- Penggunaan `koinViewModel()` di layar Compose untuk memperoleh instance ViewModel secara otomatis.

### 3. Debugging & Analisis Stack Trace
Mempelajari cara membaca *stack trace* saat terjadi crash (membedakan error pembungkus terluar dengan `Caused by` penyebab aslinya) serta menyaring Logcat di Android Studio menggunakan filter seperti `package:mine`, `is:crash`, dan `message:LaporKampus`.

### Hasil Pengujian Test
Semua unit test telah dijalankan melalui perintah `./gradlew :shared:jvmTest` dan berhasil lulus (GREEN) 100%.

---

## Pembagian Kerja dan Alat Bantu

- **Yayan Sofhian:** Mengerjakan project mulai dari menulis dan mengatur kode, mencoba setiap fitur yang dipraktikkan, membuat model data laporan, sampai menjalankan pengujian aplikasi.
- **ChatGPT:** Digunakan sebagai alat bantu untuk memahami materi, berdiskusi tentang kode, mencari solusi ketika mengalami kendala, dan membantu menyusun dokumentasi.

## Kesimpulan

Dari praktikum yang sudah dikerjakan, saya mendapatkan banyak pengalaman baru dalam menggunakan Kotlin Multiplatform. Awalnya saya hanya mencoba mengubah tampilan aplikasi sederhana, kemudian mulai belajar bagaimana Coroutines, Flow, dan StateFlow bekerja.

Selain itu, melalui checkpoint LaporKampus, saya juga belajar membuat model data dan memahami bagaimana status sebuah laporan bisa berubah dari awal sampai selesai.

Materi yang sudah dipelajari ini tentunya masih menjadi dasar, dan nantinya akan saya gunakan untuk melanjutkan pengembangan aplikasi LaporKampus pada praktikum berikutnya.
