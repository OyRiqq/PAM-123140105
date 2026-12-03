package ui.bagian2

/**
 * Salinan model data dari Modul 2 / Pertemuan 2 agar seluruh latihan Bagian 2
 * siap dijalankan secara mandiri di `commonMain/ui`.
 */
sealed class StatusLaporan {
    data object Baru : StatusLaporan()
    data class Diproses(val petugas: String) : StatusLaporan()
    data class Selesai(val catatan: String) : StatusLaporan()
    data class Ditolak(val alasan: String) : StatusLaporan()
}

data class Laporan(
    val id: Int,
    val judul: String,
    val lokasi: String,
    val fotoUrl: String?,
    val status: StatusLaporan = StatusLaporan.Baru
)

val contohLaporanBagian2 = listOf(
    Laporan(1, "Proyektor mati", "GKU 1 R201", null),
    Laporan(2, "AC mati", "GKU 2 R305", null, StatusLaporan.Diproses("Pak Joko")),
    Laporan(3, "Keran bocor", "Perpustakaan", "https://contoh.id/foto.jpg", StatusLaporan.Selesai("Keran diganti"))
)
