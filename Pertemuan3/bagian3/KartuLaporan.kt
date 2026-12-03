package ui.bagian3

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp

/**
 * Bagian 3 No. 1: Komponen reusable `KartuLaporan` dengan parameter opsional `ringkas`
 * dan callback `onKlik`.
 */
@Composable
fun KartuLaporan(
    laporan: Laporan,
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
                    text = laporan.judul,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                if (!ringkas) {
                    Text(laporan.lokasi, color = Color.Gray)
                }
            }
            LabelStatus(laporan.status)
        }
    }
}

/**
 * Demonstrasi pemakaian `KartuLaporan` dengan tiga cara berbeda:
 * 1. Hanya parameter wajib (`laporan`).
 * 2. Mode ringkas (`ringkas = true`) tanpa menampilkan lokasi.
 * 3. Dengan lambda aksi (`onKlik = { ... }`).
 */
@Composable
fun DemoTigaCaraKartuLaporan(
    laporan: Laporan,
    bukaDetail: (Int) -> Unit = { id -> println("Buka detail laporan #$id") }
) {
    MaterialTheme {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Cara 1: default lengkap, tanpa aksi khusus
            KartuLaporan(laporan)

            // Cara 2: mode ringkas (lokasi disembunyikan)
            KartuLaporan(laporan, ringkas = true)

            // Cara 3: dengan callback onKlik untuk membuka detail
            KartuLaporan(laporan, onKlik = { bukaDetail(laporan.id) })
        }
    }
}
