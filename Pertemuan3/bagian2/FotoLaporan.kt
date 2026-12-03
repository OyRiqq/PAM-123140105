package ui.bagian2

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Bagian 2 No. 3: FotoLaporan dengan urutan normal vs urutan anak Box ditukar.
 */
@Composable
fun FotoLaporan(laporan: Laporan) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(160.dp),
        contentAlignment = Alignment.TopEnd
    ) {
        FotoAtauKosong(laporan.fotoUrl)
        LabelStatus(laporan.status)
    }
}

/**
 * Varian untuk membuktikan efek menukar urutan anak Box:
 * `LabelStatus` digambar lebih dulu, lalu `FotoAtauKosong` (yang memakai `fillMaxSize()`)
 * digambar belakangan sehingga menutupi seluruh Box dan menyembunyikan `LabelStatus`.
 */
@Composable
fun FotoLaporanUrutanDitukar(laporan: Laporan) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(160.dp),
        contentAlignment = Alignment.TopEnd
    ) {
        LabelStatus(laporan.status)
        FotoAtauKosong(laporan.fotoUrl)
    }
}

@Composable
fun DemoPerbandinganUrutanBox(laporan: Laporan) {
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Urutan benar (Foto dulu, lalu LabelStatus):")
        FotoLaporan(laporan)
        Text("Urutan ditukar (LabelStatus dulu, lalu Foto fillMaxSize):")
        FotoLaporanUrutanDitukar(laporan)
    }
}
