package pertemuan4.bagian2

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// 1. KolomTeks stateless
@Composable
fun KolomTeks(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        modifier = modifier.fillMaxWidth()
    )
}

// 1 & 2. FormLaporan pakai KolomTeks + tombol Kosongkan
@Composable
fun FormLaporanHoisted(modifier: Modifier = Modifier) {
    var judul by remember { mutableStateOf("") }
    var lokasi by remember { mutableStateOf("") }
    var deskripsi by remember { mutableStateOf("") }

    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        KolomTeks("Judul", judul, { judul = it })
        KolomTeks("Lokasi", lokasi, { lokasi = it })
        KolomTeks("Deskripsi", deskripsi, { deskripsi = it })

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(
                onClick = {
                    judul = ""
                    lokasi = ""
                    deskripsi = ""
                }
            ) {
                Text("Kosongkan")
            }
        }

        Text("Pratinjau: $judul | $lokasi | $deskripsi")
    }
}

// 3. Contoh kesalahan umum (state disimpan di dalam anak sehingga tidak bisa dikosongkan dari luar)
@Composable
fun KolomTeksStatefulSalah(label: String) {
    var teks by remember { mutableStateOf("") }
    OutlinedTextField(value = teks, onValueChange = { teks = it }, label = { Text(label) })
}