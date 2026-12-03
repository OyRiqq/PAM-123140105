package ui.bagian3

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Bagian 3 No. 2: DaftarLaporan dengan LazyColumn dan `key = { it.id }`.
 */
@Composable
fun DaftarLaporan(
    semua: List<Laporan>,
    onPilih: (Laporan) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(semua, key = { it.id }) { laporan ->
            KartuLaporan(laporan, onKlik = { onPilih(laporan) })
        }
    }
}

/**
 * Bagian 3 No. 2: LayarUtama menampilkan hanya laporan yang BELUM Selesai,
 * terurut terbaru di atas (`sortedByDescending { it.id }`).
 */
@Composable
fun LayarUtama(
    semua: List<Laporan>,
    onTambah: () -> Unit = {},
    onPilih: (Laporan) -> Unit = { println("Dipilih #${it.id}") }
) {
    val belumSelesaiTerbaru = semua
        .filter { it.status !is StatusLaporan.Selesai }
        .sortedByDescending { it.id }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = onTambah) {
                Icon(Icons.Default.Add, contentDescription = "Buat laporan")
            }
        }
    ) { padding ->
        Column(Modifier.padding(padding)) {
            Text(
                text = "LaporKampus",
                fontSize = 28.sp,
                modifier = Modifier.padding(start = 16.dp, top = 16.dp, end = 16.dp)
            )
            Text(
                text = "${belumSelesaiTerbaru.size} laporan aktif (belum selesai)",
                color = Color.Gray,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
            )
            DaftarLaporan(belumSelesaiTerbaru, onPilih = onPilih)
        }
    }
}

@Composable
fun DemoLayarUtama() {
    val contoh = listOf(
        Laporan(1, "Proyektor mati", "GKU 1 R201", null, StatusLaporan.Baru),
        Laporan(2, "AC mati", "GKU 2 R305", null, StatusLaporan.Diproses("Pak Joko")),
        Laporan(3, "Keran bocor", "Perpustakaan", null, StatusLaporan.Selesai("Keran diganti")),
        Laporan(4, "Lampu koridor redup", "Gedung C Lt. 2", null, StatusLaporan.Baru),
        Laporan(5, "Kursi patah", "Lab Komputer 1", null, StatusLaporan.Ditolak("Bukan aset kampus"))
    )
    MaterialTheme {
        LayarUtama(contoh)
    }
}
