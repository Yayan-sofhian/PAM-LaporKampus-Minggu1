"""
Mock API sederhana untuk LaporKampus (Modul 6 - Networking REST API dengan Ktor).

Tidak butuh internet dan tidak butuh akun apa pun. Endpoint-nya mengikuti
kebiasaan REST di Modul 6:

    GET  /laporan       -> daftar semua laporan (array JSON)
    GET  /laporan/<id>  -> satu laporan, atau 404 kalau tidak ada
    POST /laporan       -> membuat laporan baru (server memberi id)

Server sengaja menunggu ~1,5 detik pada setiap permintaan supaya keadaan
"Memuat" di aplikasi terlihat jelas saat diambil tangkapan layarnya.
Untuk memunculkan keadaan "Gagal", cukup hentikan server ini (Ctrl+C),
lalu tekan "Coba lagi" di aplikasi.

Jalankan:  python server.py
"""
import json
import os
import time
from http.server import BaseHTTPRequestHandler, ThreadingHTTPServer

FILE_DATA = os.path.join(os.path.dirname(os.path.abspath(__file__)), "laporan.json")
# Jeda tiap permintaan (detik). Bisa diperbesar lewat env untuk mengambil
# tangkapan layar keadaan "Memuat", mis. MOCK_DELAY=8 python server.py
DELAY = float(os.environ.get("MOCK_DELAY", "1.5"))

# Kunci JSON yang dikirim server, sama persis dengan LaporanDto di aplikasi.
KUNCI = ["id", "judul", "deskripsi", "lokasi", "status", "petugas", "catatan"]


def muat():
    with open(FILE_DATA, encoding="utf-8") as f:
        return json.load(f)


def simpan(data):
    with open(FILE_DATA, "w", encoding="utf-8") as f:
        json.dump(data, f, ensure_ascii=False, indent=2)


class Handler(BaseHTTPRequestHandler):
    # HTTP/1.1 supaya koneksi bisa dipakai ulang (keep-alive).
    protocol_version = "HTTP/1.1"

    def _kirim(self, kode, isi):
        body = json.dumps(isi, ensure_ascii=False).encode("utf-8")
        self.send_response(kode)
        self.send_header("Content-Type", "application/json; charset=utf-8")
        self.send_header("Content-Length", str(len(body)))
        self.end_headers()
        self.wfile.write(body)

    def log_message(self, format, *args):
        print("Mock API: %s" % (format % args))

    def do_GET(self):
        time.sleep(DELAY)  # meniru jaringan lambat -> keadaan Memuat

        if self.path == "/laporan":
            self._kirim(200, muat())
            return

        if self.path.startswith("/laporan/"):
            bagian = self.path.split("/")[-1]
            try:
                id_ = int(bagian)
            except ValueError:
                self._kirim(400, {"pesan": "id tidak valid"})
                return
            cocok = [l for l in muat() if l["id"] == id_]
            if cocok:
                self._kirim(200, cocok[0])
            else:
                self._kirim(404, {"pesan": "laporan tidak ditemukan"})
            return

        self._kirim(404, {"pesan": "endpoint tidak dikenal"})

    def do_POST(self):
        time.sleep(DELAY)

        if self.path != "/laporan":
            self._kirim(404, {"pesan": "endpoint tidak dikenal"})
            return

        panjang = int(self.headers.get("Content-Length", 0))
        mentah = self.rfile.read(panjang) if panjang else b"{}"
        try:
            baru = json.loads(mentah or b"{}")
        except json.JSONDecodeError:
            self._kirim(400, {"pesan": "JSON tidak valid"})
            return

        data = muat()
        id_ = (max([l["id"] for l in data]) if data else 0) + 1
        item = {
            "id": id_,
            "judul": baru.get("judul", ""),
            "deskripsi": baru.get("deskripsi", ""),
            "lokasi": baru.get("lokasi", ""),
            "status": "Menunggu",
            "petugas": None,
            "catatan": None,
        }
        data.append(item)
        simpan(data)
        self._kirim(201, item)


if __name__ == "__main__":
    print("Mock API LaporKampus berjalan di http://localhost:8080")
    print("Tekan Ctrl+C untuk berhenti (untuk menguji keadaan Gagal).")
    ThreadingHTTPServer(("0.0.0.0", 8080), Handler).serve_forever()
