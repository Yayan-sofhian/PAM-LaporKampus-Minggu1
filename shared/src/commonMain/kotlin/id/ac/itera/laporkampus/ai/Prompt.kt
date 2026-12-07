package id.ac.itera.laporkampus.ai

fun susunPrompt(deskripsi: String) = buildString {
    appendLine("Kamu membantu admin fasilitas kampus ITERA.")
    appendLine("Gedung: " + GEDUNG.joinToString())
    appendLine("Kategori: " + KATEGORI.joinToString())
    appendLine("Urgensi Tinggi bila membahayakan orang.")
    appendLine("Jawab hanya dengan JSON sesuai skema.")
    appendLine("Contoh: lampu R305 GKU 2 kedip berarti")
    appendLine("kategori Listrik, gedung GKU 2, urgensi Rendah.")
    append("Deskripsi pelapor: $deskripsi")
}
