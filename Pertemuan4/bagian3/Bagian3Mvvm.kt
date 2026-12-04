package pertemuan4.bagian3

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import pertemuan4.bagian2.KolomTeks

data class LaporanMasuk(
    val id: Int,
    val judul: String,
    val lokasi: String,
    val deskripsi: String
)

object PenyimpananLaporan {
    private val _daftar = MutableStateFlow<List<LaporanMasuk>>(emptyList())
    val daftar: StateFlow<List<LaporanMasuk>> = _daftar.asStateFlow()

    fun tambah(judul: String, lokasi: String, deskripsi: String) {
        _daftar.update { lama ->
            lama + LaporanMasuk(
                id = lama.size + 1,
                judul = judul,
                lokasi = lokasi,
                deskripsi = deskripsi
            )
        }
    }
}

data class FormLaporanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val deskripsi: String = "",
    val sedangMengirim: Boolean = false,
    val pesan: String? = null
) {
    val pesanGalatJudul: String?
        get() = if (judul.isNotBlank() && judul.trim().length < 3) {
            "Judul minimal 3 huruf"
        } else {
            null
        }

    val bisaKirim: Boolean
        get() = judul.trim().length >= 3 && lokasi.isNotBlank() && !sedangMengirim
}

class FormLaporanViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState: StateFlow<FormLaporanUiState> = _uiState.asStateFlow()

    fun ubahJudul(teks: String) {
        _uiState.update { it.copy(judul = teks.take(40), pesan = null) }
    }

    fun ubahLokasi(teks: String) {
        _uiState.update { it.copy(lokasi = teks, pesan = null) }
    }

    fun ubahDeskripsi(teks: String) {
        _uiState.update { it.copy(deskripsi = teks, pesan = null) }
    }

    fun kirim() {
        val current = _uiState.value
        if (!current.bisaKirim) return
        viewModelScope.launch {
            _uiState.update { it.copy(sedangMengirim = true, pesan = null) }
            delay(500)
            PenyimpananLaporan.tambah(
                judul = current.judul.trim(),
                lokasi = current.lokasi.trim(),
                deskripsi = current.deskripsi.trim()
            )
            _uiState.update { FormLaporanUiState(pesan = "Laporan tersimpan") }
        }
    }
}

@Composable
fun FormLaporanScreen(
    vm: FormLaporanViewModel,
    modifier: Modifier = Modifier
) {
    val state by vm.uiState.collectAsState()

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        KolomTeks("Judul", state.judul, vm::ubahJudul)
        state.pesanGalatJudul?.let {
            Text(it, color = MaterialTheme.colorScheme.error)
        }
        KolomTeks("Lokasi", state.lokasi, vm::ubahLokasi)
        KolomTeks("Deskripsi", state.deskripsi, vm::ubahDeskripsi)

        Button(
            onClick = vm::kirim,
            enabled = state.bisaKirim,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (state.sedangMengirim) "Mengirim..." else "Kirim")
        }

        state.pesan?.let { Text(it) }
    }
}