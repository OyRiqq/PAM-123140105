package ui.bagian3

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Kerangka siap pakai sesuai konteks tema kelompok:
 * Aplikasi Peminjaman Buku Perpustakaan (selaras dengan model `Peminjaman` di Pertemuan 2).
 * Gunakan atau sesuaikan dengan repo kelompok jika `LayarUtama` pada README kelompok
 * memakai entitas Peminjaman Buku.
 */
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

@Composable
fun LabelStatusPeminjaman(status: StatusPeminjaman) {
    val (teks, warna) = when (status) {
        StatusPeminjaman.DIPINJAM -> "Dipinjam" to Color(0xFFF6EDCF)
        StatusPeminjaman.DIKEMBALIKAN -> "Dikembalikan" to Color(0xFFDCEFD6)
        StatusPeminjaman.TERLAMBAT -> "Terlambat" to Color(0xFFF5D6D6)
    }
    Text(
        text = teks,
        fontSize = 12.sp,
        modifier = Modifier
            .background(warna, RoundedCornerShape(50))
            .padding(horizontal = 12.dp, vertical = 4.dp)
    )
}

@Composable
fun KartuPeminjaman(
    peminjaman: Peminjaman,
    ringkas: Boolean = false,
    onKlik: () -> Unit = {}
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onKlik() },
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Text(
                    text = peminjaman.judulBuku,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                if (!ringkas) {
                    Text("Peminjam: ${peminjaman.namaPeminjam}", color = Color.Gray)
                }
            }
            LabelStatusPeminjaman(peminjaman.status)
        }
    }
}

@Composable
fun LayarUtamaPerpustakaan(
    daftar: List<Peminjaman>,
    onTambah: () -> Unit = {},
    onPilih: (Peminjaman) -> Unit = {}
) {
    val aktifTerbaru = daftar
        .filter { it.status != StatusPeminjaman.DIKEMBALIKAN }
        .sortedByDescending { it.id }

    MaterialTheme {
        Scaffold(
            floatingActionButton = {
                FloatingActionButton(onClick = onTambah) {
                    Icon(Icons.Default.Add, contentDescription = "Tambah peminjaman buku baru")
                }
            }
        ) { padding ->
            Column(Modifier.padding(padding)) {
                Text(
                    text = "Peminjaman Buku Perpustakaan",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(start = 16.dp, top = 16.dp, end = 16.dp)
                )
                Text(
                    text = "${aktifTerbaru.size} peminjaman aktif",
                    color = Color.Gray,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                )
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(aktifTerbaru, key = { it.id }) { item ->
                        KartuPeminjaman(item, onKlik = { onPilih(item) })
                    }
                }
            }
        }
    }
}
