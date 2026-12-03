package ui.bagian3

/**
 * Bagian 3 No. 4: Fungsi `ulangi` versi sendiri yang menerima lambda `(Int) -> Unit`.
 */
fun ulangi(kali: Int, aksi: (Int) -> Unit) {
    if (kali <= 0) return
    for (i in 1..kali) {
        aksi(i)
    }
}

fun main() {
    println("=== Contoh 1: Trailing lambda dengan it ===")
    ulangi(3) {
        println("Laporan ke-$it")
    }

    println("=== Contoh 2: Parameter lambda bernama untuk simulasi daftar buku ===")
    ulangi(5) { nomor ->
        println("Memeriksa buku perpustakaan #$nomor")
    }
}
