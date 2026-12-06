# Mock API LaporKampus (Modul 6)

Server kecil untuk latihan **Networking REST API dengan Ktor**. Dibuat sendiri
sesuai saran Modul 6 ("kalau kelompok belum punya server, pakai mock API buatan
sendiri"). Tidak butuh internet, tidak butuh akun, dan jawabannya JSON.

## Cara menjalankan

```bash
cd mock-api
python server.py
```

Server jalan di `http://localhost:8080`.

## Endpoint

| Method | Endpoint | Artinya |
|---|---|---|
| GET | `/laporan` | Ambil semua laporan |
| GET | `/laporan/<id>` | Ambil satu laporan (404 kalau tidak ada) |
| POST | `/laporan` | Kirim laporan baru, server memberi id |

Data disimpan di `laporan.json`. Setiap permintaan sengaja ditunda ~1,5 detik
supaya keadaan **Memuat** terlihat. Untuk memunculkan keadaan **Gagal**, hentikan
server (Ctrl+C), lalu tekan **Coba lagi** di aplikasi.

Kalau perlu jeda lebih lama (misalnya agar keadaan Memuat sempat ditangkap layar),
atur lewat lingkungan: `MOCK_DELAY=8 python server.py`.

## Pemakaian di aplikasi

- Desktop: `BASE_URL = "http://localhost:8080"` (sudah default).
- Android emulator: ganti menjadi `http://10.0.2.2:8080` (10.0.2.2 = localhost
  dilihat dari dalam emulator).
