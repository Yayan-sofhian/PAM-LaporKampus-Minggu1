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
|---|---|---|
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
|---|---|---|
| ![Beranda](screenshots/04_beranda.png) | ![Detail](screenshots/05_detail.png) | ![Form](screenshots/06_form.png) |

| Asisten | Profil |
|---|---|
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
|---|---|---|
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
|---|---|---|
| ![Memuat](screenshots/09_memuat.png) | ![Berhasil](screenshots/10_berhasil.png) | ![Gagal](screenshots/11_gagal.png) |

Keadaan **Gagal** saya munculkan dengan mematikan server (`Ctrl+C`), lalu menekan **Coba lagi** di aplikasi. Setelah server dijalankan lagi dan tombol ditekan, daftar kembali tampil. Dengan begitu, ketiga keadaan benar-benar sudah saya coba, bukan hanya ditulis di kode.

> Catatan: di Android emulator, alamat server diganti menjadi `http://10.0.2.2:8080` karena `10.0.2.2` adalah localhost yang dilihat dari dalam emulator. Izin `INTERNET` juga sudah ditambahkan di `AndroidManifest.xml`.

---

## Pembagian Kerja dan Alat Bantu

- **Yayan Sofhian:** Mengerjakan project mulai dari menulis dan mengatur kode, mencoba setiap fitur yang dipraktikkan, membuat model data laporan, sampai menjalankan pengujian aplikasi.
- **ChatGPT:** Digunakan sebagai alat bantu untuk memahami materi, berdiskusi tentang kode, mencari solusi ketika mengalami kendala, dan membantu menyusun dokumentasi.

## Kesimpulan

Dari praktikum yang sudah dikerjakan, saya mendapatkan banyak pengalaman baru dalam menggunakan Kotlin Multiplatform. Awalnya saya hanya mencoba mengubah tampilan aplikasi sederhana, kemudian mulai belajar bagaimana Coroutines, Flow, dan StateFlow bekerja.

Selain itu, melalui checkpoint LaporKampus, saya juga belajar membuat model data dan memahami bagaimana status sebuah laporan bisa berubah dari awal sampai selesai.

Materi yang sudah dipelajari ini tentunya masih menjadi dasar, dan nantinya akan saya gunakan untuk melanjutkan pengembangan aplikasi LaporKampus pada praktikum berikutnya.
