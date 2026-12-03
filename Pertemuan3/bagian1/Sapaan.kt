package ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp

/**
 * Bagian 1 No. 1: Composable SapaanPelapor.
 * Catatan: Gunakan androidx.compose.ui.graphics.Color (bukan java.awt.Color).
 * Untuk proyek KMP penuh, salin berkas ini ke folder `shared/src/commonMain/kotlin/ui/Sapaan.kt`
 * lalu jalankan target Android dan Desktop.
 */
@Composable
fun SapaanPelapor(nama: String) {
    Text(
        text = "Halo, $nama",
        fontSize = 24.sp,
        color = Color(0xFF1F2937)
    )
}

@Composable
fun AppBagian1Sapaan() {
    MaterialTheme {
        SapaanPelapor(nama = "Rina")
    }
}
