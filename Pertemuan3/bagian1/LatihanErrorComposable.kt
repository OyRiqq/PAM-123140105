package ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable

/**
 * Bagian 1 No. 2: Memanggil Composable dari fungsi biasa vs fungsi @Composable.
 *
 * Contoh kode yang menyebabkan error kompilasi (sengaja dikomentari agar file tetap valid):
 *
 * fun panggilSapaanDariFungsiBiasa() {
 *     SapaanPelapor(nama = "Rina")
 * }
 *
 * Pesan error dari Compose Compiler:
 * `@Composable invocations can only happen from the context of a @Composable function`
 *
 * Perbaikan:
 * Tambahkan anotasi `@Composable` pada fungsi pemanggil (dan gunakan PascalCase).
 */
@Composable
fun PanggilSapaanDenganBenar() {
    MaterialTheme {
        SapaanPelapor(nama = "Rina")
    }
}
