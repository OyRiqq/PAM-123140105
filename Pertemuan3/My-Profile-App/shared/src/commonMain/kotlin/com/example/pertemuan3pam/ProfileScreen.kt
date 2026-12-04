package com.example.pertemuan3pam

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pertemuan3pam.components.InfoItem
import com.example.pertemuan3pam.components.ProfileActionButtons
import com.example.pertemuan3pam.components.ProfileCard
import com.example.pertemuan3pam.components.ProfileHeader
import com.example.pertemuan3pam.components.ProfileStatsRow
import com.example.pertemuan3pam.components.SkillChipsList
import com.example.pertemuan3pam.theme.BackgroundWarm
import com.example.pertemuan3pam.theme.OrangeBorder
import com.example.pertemuan3pam.theme.OrangeContainer
import com.example.pertemuan3pam.theme.OrangeDark
import com.example.pertemuan3pam.theme.OrangePrimary
import com.example.pertemuan3pam.theme.SurfaceWhite
import com.example.pertemuan3pam.theme.TextMuted
import com.example.pertemuan3pam.theme.TextPrimary
import com.example.pertemuan3pam.theme.TextSecondary
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.painterResource
import pertemuan3pam.shared.generated.resources.Res
import pertemuan3pam.shared.generated.resources.avatar_profile
import pertemuan3pam.shared.generated.resources.ic_edit
import pertemuan3pam.shared.generated.resources.ic_email
import pertemuan3pam.shared.generated.resources.ic_location
import pertemuan3pam.shared.generated.resources.ic_phone
import pertemuan3pam.shared.generated.resources.ic_verified
import pertemuan3pam.shared.generated.resources.tes_profil_pam

/**
 * Halaman Utama: My Profile App
 *
 * Mengimplementasikan semua instruksi tugas:
 * 1. Halaman Profile:
 *    - Header dengan foto profil circular dan nama
 *    - Bio / deskripsi singkat
 *    - List informasi: Email, Phone, Location
 * 2. Minimal 3 Composable Functions yang reusable:
 *    - ProfileHeader
 *    - InfoItem
 *    - ProfileCard
 * 3. Menggunakan minimal: Column, Row, Box, Card, Text, Button, Image/Icon
 * 4. Tampilan minimalis modern didominasi warna putih dan oranye.
 */
@Composable
fun ProfileScreen(modifier: Modifier = Modifier) {
    val scrollState = rememberScrollState()
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()

    // State interaktif untuk tombol status koneksi / follow
    var isConnected by remember { mutableStateOf(false) }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = BackgroundWarm,
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(scrollState),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Top Bar Minimalis
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(SurfaceWhite)
                    .padding(horizontal = 20.dp, vertical = 14.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Title Aplikasi
                    Text(
                        text = "Profil Saya",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )

                    Spacer(modifier = Modifier.weight(1f))

                    // Status Pill "Aktif"
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = OrangeContainer,
                        border = androidx.compose.foundation.BorderStroke(1.dp, OrangeBorder)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(7.dp)
                                    .background(OrangePrimary, CircleShape)
                            )
                            Spacer(modifier = Modifier.width(5.dp))
                            Text(
                                text = "Aktif",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = OrangeDark
                            )
                        }
                    }
                }
            }

            // 1. REUSABLE COMPOSABLE: ProfileHeader
            // Menampilkan foto circular (Image), nama, dan peran dengan estetika putih-oranye
            ProfileHeader(
                name = "Ariq Ramadhinov Ronny",
                role = "Theory Crafter",
                avatarPainter = painterResource(Res.drawable.tes_profil_pam),
                isVerified = true,
                tagline = "Keep Exploring the Multiverse."
            )

            // Baris Statistik (Row + Card + Text)
            ProfileStatsRow(
                projectsCount = "3",
                experienceYears = "21 Thn",
                ratingScore = "5.0 ★"
            )

            // Tombol Aksi Cepat (Button & OutlinedButton)
            ProfileActionButtons(
                onContactClick = {
                    coroutineScope.launch {
                        snackbarHostState.showSnackbar("Membuka formulir kontak...")
                    }
                },
                onShareClick = {
                    coroutineScope.launch {
                        snackbarHostState.showSnackbar("Tautan profil berhasil disalin!")
                    }
                }
            )

            // Tombol Interaktif Koneksi / Ikuti (Demonstrasi Button dengan State)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 4.dp)
            ) {
                Button(
                    onClick = {
                        isConnected = !isConnected
                        coroutineScope.launch {
                            val msg = if (isConnected) "Anda sekarang terhubung dengan Ariq Ramadhinov Ronny!" else "Koneksi dibatalkan."
                            snackbarHostState.showSnackbar(msg)
                        }
                    },
                    modifier = Modifier.fillMaxWidth().height(44.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isConnected) OrangeContainer else SurfaceWhite,
                        contentColor = if (isConnected) OrangeDark else OrangePrimary
                    ),
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        if (isConnected) OrangeDark else OrangeBorder
                    )
                ) {
                    Text(
                        text = if (isConnected) "✓ Terhubung" else "+ Tambah Koneksi",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // 2. REUSABLE COMPOSABLE: ProfileCard - Bagian Tentang Saya (Bio)
            ProfileCard(
                title = "Tentang Saya"
            ) {
                // Teks Bio / Deskripsi Singkat
                Text(
                    text = "Halo! Saya seorang pembuat teori yang berfokus pada penyimpangan pemahaman yang ada di dunia menggunakan pemahaman saya yang di luar nalar. Senang berbicara dengan kalian. Hehe.",
                    fontSize = 14.sp,
                    lineHeight = 22.sp,
                    color = TextSecondary
                )

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = "Keahlian Utama:",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = TextPrimary
                )

                Spacer(modifier = Modifier.height(8.dp))

                // List Chip Keahlian
                SkillChipsList(
                    skills = listOf(
                        "Grinding",
                        "Kecerdasan Spasial",
                        "Dewa Waktu",
                        "Dewa Ruang",
                        "Antimatter",
                        "Pencipta Laut",
                        "Pencipta Daratan"
                    )
                )
            }

            // 3. REUSABLE COMPOSABLE: ProfileCard - Bagian List Informasi
            ProfileCard(
                title = "Informasi Kontak",
                trailingAction = {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = OrangeContainer
                    ) {
                        Text(
                            text = "3 Info",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Medium,
                            color = OrangeDark,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }
            ) {
                // List informasi menggunakan REUSABLE COMPOSABLE: InfoItem

                // Item 1: Email
                InfoItem(
                    icon = painterResource(Res.drawable.ic_email),
                    label = "Alamat Email",
                    value = "ariq.123140097@student.itera.ac.id",
                    actionBadge = "Salin",
                    onClick = {
                        coroutineScope.launch {
                            snackbarHostState.showSnackbar("Email berhasil disalin!")
                        }
                    }
                )

                // Divider halus
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(OrangeBorder.copy(alpha = 0.25f))
                )

                // Item 2: Phone
                InfoItem(
                    icon = painterResource(Res.drawable.ic_phone),
                    label = "Nomor Telepon",
                    value = "+62 812-3456-7890",
                    actionBadge = "Panggil",
                    onClick = {
                        coroutineScope.launch {
                            snackbarHostState.showSnackbar("Membuka dialer untuk +62 812-3456-7890...")
                        }
                    }
                )

                // Divider halus
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(OrangeBorder.copy(alpha = 0.25f))
                )

                // Item 3: Location
                InfoItem(
                    icon = painterResource(Res.drawable.ic_location),
                    label = "Lokasi",
                    value = "Bekasi, Jawa Barat",
                    actionBadge = "Peta",
                    onClick = {
                        coroutineScope.launch {
                            snackbarHostState.showSnackbar("Lokasi: Bekasi, Jawa Barat, Indonesia")
                        }
                    }
                )
            }

            // Card Tambahan: Ringkasan Pendidikan & Status
            ProfileCard(
                title = "Pendidikan & Status"
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .background(OrangePrimary, CircleShape)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = "Teknik Informatika - S1",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = TextPrimary
                        )
                        Text(
                            text = "Institut Teknologi Sumatera • 2023 - Sekarang",
                            fontSize = 12.sp,
                            color = TextSecondary
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Footer Watermark Minimalis
            Text(
                text = "Tugas Pertemuan 3 PAM • My Profile App",
                fontSize = 12.sp,
                color = TextMuted,
                textAlign = TextAlign.Center
            )
        }
    }
}
