import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withContext
import kotlin.system.measureTimeMillis

suspend fun ambilLaporan(id: Int): String {
    delay(1000)
    return "Laporan #$id"
}

suspend fun ambilRiwayat1500(id: Int): List<String> {
    delay(1500)
    return listOf("Dikirim 08.10", "Diterima 08.40 (id=$id)")
}

suspend fun ambilRiwayat800(id: Int): List<String> {
    delay(800)
    return listOf("Dikirim 08.10", "Diterima 08.40 (id=$id)")
}

// Bagian 2 No. 3: pindah ke dispatcher IO di commonMain
suspend fun muatDetail(id: Int): String = withContext(Dispatchers.IO) {
    ambilLaporan(id)
}

fun main() = runBlocking {
    // Bagian 2 No. 1: delay(1500) pada ambilRiwayat
    // Tebakan awal: bersamaan ~1500 ms, berurutan ~2500 ms
    val bersamaan1500 = measureTimeMillis {
        val laporan = async { ambilLaporan(7) }
        val riwayat = async { ambilRiwayat1500(7) }
        laporan.await()
        riwayat.await()
    }

    val berurutan1500 = measureTimeMillis {
        ambilLaporan(7)
        ambilRiwayat1500(7)
    }

    println("[No. 1] Bersamaan (1000 vs 1500 ms): $bersamaan1500 ms")
    println("[No. 1] Berurutan (1000 + 1500 ms): $berurutan1500 ms")

    // Bagian 2 No. 2: async { }.await() langsung per baris -> kembali ~1800 ms (1000 + 800)
    val satuBarisAwait = measureTimeMillis {
        val hasilLaporan = async { ambilLaporan(7) }.await()
        val hasilRiwayat = async { ambilRiwayat800(7) }.await()
        println("[No. 2] Ambil: $hasilLaporan & ${hasilRiwayat.size} riwayat")
    }
    println("[No. 2] async { }.await() per baris (1000 + 800 ms): $satuBarisAwait ms")

    // Bagian 2 No. 3: uji muatDetail dengan Dispatchers.IO
    val detail = muatDetail(7)
    println("[No. 3] muatDetail: $detail")
}