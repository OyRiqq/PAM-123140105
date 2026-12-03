package ui.bagian3

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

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

@Composable
fun LabelStatus(status: StatusLaporan) {
    val (teks, warna) = when (status) {
        StatusLaporan.Baru -> "Baru" to Color(0xFFE6E2D6)
        is StatusLaporan.Diproses -> "Diproses" to Color(0xFFF6EDCF)
        is StatusLaporan.Selesai -> "Selesai" to Color(0xFFDCEFD6)
        is StatusLaporan.Ditolak -> "Ditolak" to Color(0xFFF5D6D6)
    }
    Text(
        text = teks,
        fontSize = 12.sp,
        modifier = Modifier
            .background(warna, RoundedCornerShape(50))
            .padding(horizontal = 12.dp, vertical = 4.dp)
    )
}
