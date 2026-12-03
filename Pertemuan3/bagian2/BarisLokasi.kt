package ui.bagian2

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

/**
 * Bagian 2 No. 2: BarisLokasi dengan `weight(2f)` pada lokasi dan `weight(1f)` pada waktu.
 *
 * Penjelasan hasil:
 * - Ikon Place mengambil lebar sesuai ukurannya sendiri.
 * - Sisa lebar baris dibagi dengan rasio 2 : 1 (2/3 untuk `lokasi`, 1/3 untuk `waktu`).
 * - Tidak seperti versi modul (hanya `lokasi` yang diberi `weight(1f)` sehingga `waktu`
 *   menempel pas di kanan), di sini `waktu` mendapat jatah ruang tetap 1/3 sisa lebar.
 *   Secara default teks `waktu` rata kiri di dalam kotak 1/3-nya, sehingga tampak mulai di
 *   posisi 2/3 baris (tambahkan `textAlign = TextAlign.End` jika ingin menempel ke kanan).
 */
@Composable
fun BarisLokasi(lokasi: String, waktu: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(Icons.Default.Place, contentDescription = null)
        Text(
            text = lokasi,
            modifier = Modifier.weight(2f)
        )
        Text(
            text = waktu,
            color = Color.Gray,
            textAlign = TextAlign.End,
            modifier = Modifier.weight(1f)
        )
    }
}
