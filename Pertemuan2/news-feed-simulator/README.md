# Tugas PAM - Pertemuan 2: News Feed Simulator (KMP & Compose)

Nama : Ariq Ramadhinov Ronny  
NIM : 123140105 
Kelas : RA

---

## Cara Menjalankan Program

1. Buka proyek ini menggunakan **Android Studio** (versi Koala atau yang lebih baru).
2. Tunggu proses *Gradle Sync* selesai.
3. Pilih perangkat Emulator Android atau perangkat fisik pada panel konfigurasi di atas.
4. Klik tombol **Run** (ikon panah hijau) untuk menjalankan aplikasi.

---

## Tampilan Aplikasi (Running Screenshot)

![News Feed Simulator Running](./img.png)

---

## Fitur Implementasi

| No | Kriteria Tugas | Letak Kode (`App.kt`) | Deskripsi Singkat |
| :---: | :--- | :--- | :--- |
| **1** | **Flow Simulasi Berita (2 Detik)** | `LaunchedEffect` & `flow { ... }` | Menggunakan Kotlin Flow builder dengan `delay(2000L)` untuk memancarkan data berita simulasi baru secara berkala setiap 2 detik. |
| **2** | **Filter Kategori Berita** | `ScrollableTabRow` & `filteredNews` | Menyaring aliran data secara reaktif berdasarkan tab kategori yang dipilih pengguna (*All*, *Tech*, *Sports*, *Politics*, *Gaming*) menggunakan operator `.filter { ... }`. |
| **3** | **Transform Data ke Format Tampilan** | `filteredNews` | Mengubah format objek berita mentah menjadi *string* teks berformat khusus menggunakan operator `.map { ... }`. |
| **4** | **StateFlow Jumlah Berita Dibaca** | `MutableStateFlow` & `collectAsState()` | Menggunakan `MutableStateFlow` yang dipadukan dengan Jetpack Compose state management untuk melacak total berita yang berhasil dibaca secara *real-time*. |
| **5** | **Coroutines Fetch Detail Berita (Async)** | `scope.launch(Dispatchers.Default)` | Mensimulasikan proses asinkron saat tombol "Baca" diklik menggunakan Coroutines di *background* tanpa memblokir UI. |
| **Bonus** | **Exception Handling (.catch)** | Di dalam blok `newsFlow` | Menambahkan operator `.catch { ... }` untuk menangani eror pada aliran data Flow. |

---

## Struktur Proyek

```text
Pertemuan2PAM/
├── androidApp/               # Modul target platform Android
│   └── src/main/kotlin/...   # MainActivity.kt
└── shared/                   # Modul Shared (KMP & Compose UI)
    └── src/commonMain/kotlin/com/example/pertemuan2pam/
        └── App.kt            # Implementasi utama UI, Flow, StateFlow, dan Coroutines