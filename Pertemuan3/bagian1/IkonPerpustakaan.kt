package ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/**
 * Bagian 1 No. 4: Tiga ikon dengan contentDescription yang bermakna
 * untuk konteks aplikasi peminjaman buku perpustakaan kelompok.
 *
 * Catatan aksesibilitas (Modul 03 hal. 13):
 * - Isi `contentDescription` dengan arti/tujuan aksi ikon untuk pembaca layar,
 *   bukan deskripsi bentuk visualnya (misal bukan "Ikon kaca pembesar").
 * - Jika ikon hanya hiasan dan sudah ada teks penjelas di sebelahnya, isi `null`.
 */
@Composable
fun IkonPerpustakaan() {
    Row(
        modifier = Modifier.padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Icon(
            imageVector = Icons.Default.Add,
            contentDescription = "Tambah peminjaman buku baru",
            tint = Color(0xFF1E40AF)
        )
        Icon(
            imageVector = Icons.Default.Search,
            contentDescription = "Cari judul buku atau nama peminjam",
            tint = Color(0xFF374151)
        )
        Icon(
            imageVector = Icons.Default.Warning,
            contentDescription = "Status peminjaman terlambat dikembalikan",
            tint = Color(0xFF8C1515)
        )
    }
}
