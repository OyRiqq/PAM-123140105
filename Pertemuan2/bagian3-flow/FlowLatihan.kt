import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.runBlocking
import kotlin.system.measureTimeMillis

// Memakai model & label() dari Bagian 1 (pastikan LaporanModel.kt ada di scope/file yang sama saat di-run)
fun pantauStatus(id: Int): Flow<StatusLaporan> = flow {
    emit(StatusLaporan.Baru)
    delay(1500)
    emit(StatusLaporan.Diproses("Pak Joko"))
    delay(2000)
    emit(StatusLaporan.Selesai("Lampu proyektor diganti (id=$id)"))
}

class SumberLaporanPalsu {
    fun pantau(id: Int): Flow<Laporan> = flow {
        val dasar = Laporan(
            id = id,
            judul = "Proyektor mati",
            lokasi = "GKU 1 R201",
            fotoUrl = null,
            status = StatusLaporan.Baru
        )
        emit(dasar)
        delay(1000)
        emit(dasar.copy(status = StatusLaporan.Diproses("Pak Joko")))
        delay(1000)
        emit(dasar.copy(status = StatusLaporan.Selesai("Sudah diperbaiki")))
    }
}

fun main() = runBlocking {
    val aliran = pantauStatus(7)

    // Bagian 3 No. 1: collect dua kali berturut-turut
    val durasiDuaKaliCollect = measureTimeMillis {
        println("--- Collect ke-1 ---")
        aliran.collect { println(it.label()) }

        println("--- Collect ke-2 ---")
        aliran.collect { println(it.label()) }
    }
    println("Total waktu 2x collect: $durasiDuaKaliCollect ms")

    // Bagian 3 No. 2: urutan benar (filter sebelum map)
    println("--- Filter lalu Map ---")
    pantauStatus(7)
        .filter { it !is StatusLaporan.Baru }
        .map { it.label() }
        .collect { println("Notifikasi: $it") }

    // Bagian 3 No. 3: pantau dengan copy(status = ...)
    println("--- SumberLaporanPalsu.pantau ---")
    SumberLaporanPalsu().pantau(7).collect { laporan ->
        println("${laporan.ringkas()} -> ${laporan.status.label()}")
    }
}