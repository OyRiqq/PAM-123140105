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
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Bagian 1 No. 4: Menulis ulang state yang sama (`judul`) dengan tiga gaya penulisan.
 *
 * Ketiga gaya di bawah memiliki makna dan perilaku Compose yang sama persis:
 * 1. Property delegate `by` -> paling ringkas (`judul = it`).
 * 2. Objek `MutableState<String>` dengan `.value` -> umum pada dokumentasi lama (`judul.value = it`).
 * 3. Destructuring `(nilai, ubahNilai)` -> mirip gaya React `useState` (`setJudul(it)`).
 */
@Composable
fun FormTigaGayaPenulisanState() {
    // Gaya 1: Delegate `by` (butuh import getValue & setValue)
    var judulDelegate by remember { mutableStateOf("") }

    // Gaya 2: State object dengan properti `.value`
    val judulStateObj = remember { mutableStateOf("") }

    // Gaya 3: Destructuring pair (getter, setter)
    val (judulDestruct, setJudulDestruct) = remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        OutlinedTextField(
            value = judulDelegate,
            onValueChange = { judulDelegate = it },
            label = { Text("Gaya 1: by remember") },
            modifier = Modifier.fillMaxWidth()
        )
        Text("${judulDelegate.length} dari 40 karakter")

        OutlinedTextField(
            value = judulStateObj.value,
            onValueChange = { judulStateObj.value = it },
            label = { Text("Gaya 2: .value") },
            modifier = Modifier.fillMaxWidth()
        )
        Text("${judulStateObj.value.length} dari 40 karakter")

        OutlinedTextField(
            value = judulDestruct,
            onValueChange = { setJudulDestruct(it) },
            label = { Text("Gaya 3: (judul, setJudul)") },
            modifier = Modifier.fillMaxWidth()
        )
        Text("${judulDestruct.length} dari 40 karakter")
    }
}

@Composable
fun DemoBagian1No4() {
    MaterialTheme {
        FormTigaGayaPenulisanState()
    }
}
