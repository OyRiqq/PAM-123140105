package ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Bagian 1 No. 3: Composable TombolAksi berisi satu Button, satu OutlinedButton, dan satu TextButton.
 */
@Composable
fun TombolAksi(
    onKirim: () -> Unit = {},
    onSimpanDraf: () -> Unit = {},
    onBatal: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Aksi utama
        Button(
            onClick = onKirim,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Kirim laporan")
        }

        // Aksi sekunder
        OutlinedButton(
            onClick = onSimpanDraf,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Simpan draf")
        }

        // Aksi ringan
        TextButton(
            onClick = onBatal,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Batal")
        }
    }
}
