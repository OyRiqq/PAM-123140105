package ui.bagian2

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/**
 * Bagian 2 No. 4: Pembuktian urutan Modifier:
 * `padding(16.dp).background(...).padding(8.dp)`
 *
 * Penjelasan hasil:
 * 1. `padding(16.dp)` pertama memberi ruang transparan 16 dp di LUAR warna latar (sebagai margin luar).
 * 2. `background(Color(0xFFF6EDCF))` mewarnai kotak yang ada di dalam batas 16 dp tersebut.
 * 3. `padding(8.dp)` kedua memberi ruang 8 dp di DALAM warna latar antara tepi kotak kuning dan teks.
 */
@Composable
fun EksperimenModifier() {
    MaterialTheme {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Batas luar diberi border abu-abu agar padding luar 16.dp terlihat jelas:")

            Text(
                text = "Diproses",
                modifier = Modifier
                    .border(1.dp, Color.Gray)
                    .padding(16.dp)
                    .background(Color(0xFFF6EDCF))
                    .padding(8.dp)
            )

            Text(
                text = "Tanpa border (sesuai soal):",
                modifier = Modifier.padding(top = 8.dp)
            )

            Text(
                text = "Diproses",
                modifier = Modifier
                    .padding(16.dp)
                    .background(Color(0xFFF6EDCF))
                    .padding(8.dp)
            )
        }
    }
}
