package id.ac.itera.laporkampus.ai

import id.ac.itera.laporkampus.ai.AsistenLaporan
import id.ac.itera.laporkampus.ai.SaranLaporan

class AsistenGagal : AsistenLaporan {
    override suspend fun sarankan(isi: String) =
        Result.failure<SaranLaporan>(IllegalStateException("kuota habis"))
}
