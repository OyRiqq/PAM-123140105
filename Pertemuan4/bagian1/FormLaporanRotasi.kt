package pertemuan4.bagian1

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Bagian 1 No. 3: Perbandingan `remember` vs `rememberSaveable` saat rotasi layar di emulator Android.
 *
 * Hasil pengamatan rotasi layar (Portrait -> ketik "GKU 2 R305" -> Landscape):
 * - Kolom dengan `remember`: bertahan saat recomposition biasa, tetapi HILANG (kembali kosong "")
 *   ketika layar diputar karena Android menghancurkan dan membuat ulang `Activity` (configuration change).
 * - Kolom dengan `rememberSaveable`: bertahan baik saat recomposition maupun saat layar diputar,
 *   karena `rememberSaveable` menyimpan tipe data sederhana (seperti `String`) ke `Bundle` /
 *   `SavedStateRegistry` dan memulihkannya ketika `Activity` baru dibuat.
 */
@Composable
fun FormPerbandinganRotasi() {
    var lokasiRemember by remember { mutableStateOf("") }
    var lokasiSaveable by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Uji Rotasi: remember vs rememberSaveable",
            style = MaterialTheme.typography.titleMedium
        )

        OutlinedTextField(
            value = lokasiRemember,
            onValueChange = { lokasiRemember = it },
            label = { Text("Lokasi (remember)") },
            modifier = Modifier.fillMaxWidth()
        )
        Text("Isi remember: \"$lokasiRemember\" (${lokasiRemember.length} karakter)")

        OutlinedTextField(
            value = lokasiSaveable,
            onValueChange = { lokasiSaveable = it },
            label = { Text("Lokasi (rememberSaveable)") },
            modifier = Modifier.fillMaxWidth()
        )
        Text("Isi rememberSaveable: \"$lokasiSaveable\" (${lokasiSaveable.length} karakter)")
    }
}

@Composable
fun DemoBagian1No3() {
    MaterialTheme {
        FormPerbandinganRotasi()
    }
}
