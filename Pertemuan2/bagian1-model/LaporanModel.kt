data class Laporan(
    val id: Int,
    val judul: String,
    val lokasi: String,
    val fotoUrl: String?,
    val status: StatusLaporan = StatusLaporan.Baru
)

sealed class StatusLaporan {
    data object Baru : StatusLaporan()
    data class Diproses(val petugas: String) : StatusLaporan()
    data class Selesai(val catatan: String) : StatusLaporan()
    data class Ditolak(val alasan: String) : StatusLaporan()
    ```[cite: 12, 59]
}

fun StatusLaporan.label(): String = when (this) {
    StatusLaporan.Baru -> "Menunggu petugas"
    is StatusLaporan.Diproses -> "Ditangani $petugas"
    is StatusLaporan.Selesai -> "Selesai: $catatan"
    is StatusLaporan.Ditolak -> "Ditolak: $alasan"
        ```[cite: 14, 59]
}

fun Laporan.ringkas(): String = "#$id $judul, $lokasi"

fun Laporan.adaFoto(): Boolean = fotoUrl?.isNotBlank() ?: false

enum class StatusPeminjaman {
    DIPINJAM,
    DIKEMBALIKAN,
    TERLAMBAT
}

data class Peminjaman(
    val id: Int,
    val judulBuku: String,
    val namaPeminjam: String,
    val catatan: String? = null,
    val status: StatusPeminjaman = StatusPeminjaman.DIPINJAM
)