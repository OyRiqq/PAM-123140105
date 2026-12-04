package pertemuan4.bagian1

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue

// 1. Variabel biasa + println(it)
@Composable
fun FormLaporanVariabelBiasa() {
    var judul = ""
    Column {
        TextField(
            value = judul,
            onValueChange = {
                judul = it
                println(it)
            },
            label = { Text("Judul") }
        )
        Text("${judul.length} dari 40 karakter")
    }
}

// 2. Perbaikan dengan remember + mutableStateOf
@Composable
fun FormLaporanRemember() {
    var judul by remember { mutableStateOf("") }
    Column {
        TextField(
            value = judul,
            onValueChange = { judul = it },
            label = { Text("Judul") }
        )
        Text("${judul.length} dari 40 karakter")
    }
}

// 3. Uji rotasi: remember vs rememberSaveable
@Composable
fun FormLaporanSaveable() {
    var judul by rememberSaveable { mutableStateOf("") }
    Column {
        TextField(
            value = judul,
            onValueChange = { judul = it },
            label = { Text("Judul") }
        )
        Text("${judul.length} dari 40 karakter")
    }
}

// 4. Tiga gaya penulisan state yang sama
@Composable
fun TigaGayaState() {
    // Gaya 1: delegate `by`
    var stateBy by remember { mutableStateOf("") }
    // Gaya 2: `.value`
    val stateValue = remember { mutableStateOf("") }
    // Gaya 3: destructuring
    val (stateDestruct, setStateDestruct) = remember { mutableStateOf("") }

    Column {
        Text("by: $stateBy | value: ${stateValue.value} | destruct: $stateDestruct")
        // contoh ubah: stateBy = "AC"; stateValue.value = "AC"; setStateDestruct("AC")
    }
}