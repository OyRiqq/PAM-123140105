package pertemuan4.bagian1

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Bagian 1 No. 1: FormLaporan versi variabel biasa (`var judul = ""`) dengan `println(it)`.
 *
 * Penjelasan perilaku saat mengetik "AC":
 * - Variabel `judul` adalah variabel lokal biasa, bukan state Compose (`mutableStateOf`).
 * - Saat huruf pertama 'A' diketik, `onValueChange` dipanggil dengan `it = "A"`.
 *   `println(it)` mencetak `A` ke konsol/Logcat, lalu `judul = "A"`.
 *   Namun Compose tidak diberi tahu bahwa data berubah, sehingga tidak ada recomposition.
 * - `TextField` tetap menerima `value = ""`. Saat huruf kedua 'C' diketik, nilai di
 *   `TextField` masih kosong, sehingga `onValueChange` dipanggil dengan `it = "C"` (bukan "AC").
 *   `println(it)` mencetak `C`.
 * - Di layar, kolom judul tetap kosong dan teks di bawahnya tetap menampilkan
 *   "0 dari 40 karakter".
 */
@Composable
fun FormLaporanVariabelBiasa() {
    var judul = "" // variabel biasa (bukan state Compose)
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        TextField(
            value = judul,
            onValueChange = {
                println(it)
                judul = it
            },
            label = { Text("Judul") }
        )
        Text("${judul.length} dari 40 karakter")
    }
}

@Composable
fun DemoBagian1No1() {
    MaterialTheme {
        FormLaporanVariabelBiasa()
    }
}
