package ui.bagian3

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Bagian 3 No. 3: Data uji 200 laporan untuk membandingkan `Column + forEach` vs `LazyColumn`.
 */
val duaRatusLaporan: List<Laporan> = List(200) { i ->
    val nomor = i + 1
    val status = when (nomor % 3) {
        0 -> StatusLaporan.Selesai("Selesai #$nomor")
        1 -> StatusLaporan.Baru
        else -> StatusLaporan.Diproses("Petugas ${(nomor % 4) + 1}")
    }
    Laporan(
        id = nomor,
        judul = "Laporan ke-$nomor",
        lokasi = "GKU ${(i % 3) + 1}",
        fotoUrl = null,
        status = status
    )
}

/**
 * Versi Column + forEach:
 * - Menggambar seluruh 200 `KartuLaporan` sekaligus saat komposisi awal (lambat & boros memori).
 * - Tidak bisa digulir kecuali ditambahkan `Modifier.verticalScroll(rememberScrollState())`.
 */
@Composable
fun DaftarDenganColumnForEach(
    semua: List<Laporan> = duaRatusLaporan,
    onPilih: (Laporan) -> Unit = { println("Dipilih #${it.id}") }
) {
    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            semua.forEach { laporan ->
                KartuLaporan(laporan, onKlik = { onPilih(laporan) })
            }
        }
    }
}

/**
 * Versi LazyColumn:
 * - Hanya menggambar kartu yang terlihat di layar (plus sedikit buffer),
 *   lalu memakai ulang komponen saat pengguna menggulir (scroll tetap mulus untuk 200+ item).
 * - Parameter `key = { it.id }` menjaga identitas item saat daftar diurutkan atau disaring ulang.
 */
@Composable
fun DaftarDenganLazyColumn(
    semua: List<Laporan> = duaRatusLaporan,
    onPilih: (Laporan) -> Unit = { println("Dipilih #${it.id}") }
) {
    MaterialTheme {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(semua, key = { it.id }) { laporan ->
                KartuLaporan(laporan, onKlik = { onPilih(laporan) })
            }
        }
    }
}
