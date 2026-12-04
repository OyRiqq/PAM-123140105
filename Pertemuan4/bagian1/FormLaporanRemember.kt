package pertemuan4.bagian1

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Bagian 1 No. 2 (Bagian A): Perbaikan menggunakan `remember` dan `mutableStateOf`.
 *
 * - `mutableStateOf("")` membuat nilai yang diawasi Compose sehingga perubahan memicu recomposition.
 * - `remember { ... }` menyimpan objek state tersebut di slot komposisi agar tidak direset ke ""
 *   setiap kali composable dipanggil ulang (recomposition).
 * - `by` (delegate `getValue` dan `setValue`) memungkinkan pembacaan dan pengubahan `judul`
 *   secara langsung tanpa menulis `.value`.
 */
@Composable
fun FormLaporanDenganRemember() {
    var judul by remember { mutableStateOf("") }
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("Laporan baru") // tidak membaca `judul`, sehingga dilewati saat recomposition
        TextField(
            value = judul,
            onValueChange = { judul = it },
            label = { Text("Judul") }
        )
        Text("${judul.length} dari 40 karakter")
    }
}

/**
 * Bagian 1 No. 2 (Bagian B): Eksperimen menghapus `remember` (`mutableStateOf` tanpa `remember`).
 *
 * Yang terjadi saat dijalankan dan diketik:
 * 1. `mutableStateOf("")` memang membuat Compose tahu ada perubahan ketika `judul = it`
 *    dijalankan, sehingga Compose memicu recomposition pada `FormLaporanTanpaRemember`.
 * 2. Namun saat recomposition terjadi, seluruh badan `FormLaporanTanpaRemember` dijalankan ulang,
 *    termasuk baris `var judul by mutableStateOf("")`.
 * 3. Karena tidak dibungkus `remember { ... }`, setiap recomposition menciptakan objek
 *    `MutableState` baru dengan nilai awal kosong `""`.
 * 4. Akibatnya, `TextField` selalu kembali menerima `value = ""`, huruf yang diketik langsung
 *    hilang, kolom tetap kosong, dan penghitung karakter tetap "0 dari 40 karakter".
 */
@Suppress("UnrememberedMutableState")
@Composable
fun FormLaporanTanpaRemember() {
    var judul by mutableStateOf("")
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        TextField(
            value = judul,
            onValueChange = { judul = it },
            label = { Text("Judul (Tanpa remember)") }
        )
        Text("${judul.length} dari 40 karakter")
    }
}

@Composable
fun DemoBagian1No2() {
    MaterialTheme {
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            FormLaporanDenganRemember()
            FormLaporanTanpaRemember()
        }
    }
}
