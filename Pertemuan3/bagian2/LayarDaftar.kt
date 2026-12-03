package ui.bagian2

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Bagian 2 No. 1: LayarDaftar dengan parameter `verticalArrangement` agar mudah
 * mencoba `Arrangement.spacedBy(12.dp)`, `Arrangement.SpaceBetween`, dan `Arrangement.Center`.
 */
@Composable
fun LayarDaftar(
    semua: List<Laporan>,
    verticalArrangement: Arrangement.Vertical = Arrangement.spacedBy(12.dp)
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = verticalArrangement
    ) {
        Text("LaporKampus", fontSize = 28.sp)
        Text("${semua.size} laporan aktif", color = Color.Gray)
        semua.take(3).forEach { Text(it.judul) }
    }
}

@Composable
fun DemoLayarDaftarSpacedBy() = MaterialTheme {
    LayarDaftar(contohLaporanBagian2, verticalArrangement = Arrangement.spacedBy(12.dp))
}

@Composable
fun DemoLayarDaftarSpaceBetween() = MaterialTheme {
    LayarDaftar(contohLaporanBagian2, verticalArrangement = Arrangement.SpaceBetween)
}

@Composable
fun DemoLayarDaftarCenter() = MaterialTheme {
    LayarDaftar(contohLaporanBagian2, verticalArrangement = Arrangement.Center)
}
