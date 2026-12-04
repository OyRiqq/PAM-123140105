package com.example.pertemuan3pam.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pertemuan3pam.theme.OrangeBorder
import com.example.pertemuan3pam.theme.OrangeContainer
import com.example.pertemuan3pam.theme.OrangeDark
import com.example.pertemuan3pam.theme.OrangePrimary
import com.example.pertemuan3pam.theme.SurfaceWhite
import com.example.pertemuan3pam.theme.TextPrimary
import com.example.pertemuan3pam.theme.TextSecondary
import org.jetbrains.compose.resources.painterResource
import pertemuan3pam.shared.generated.resources.Res
import pertemuan3pam.shared.generated.resources.ic_email
import pertemuan3pam.shared.generated.resources.ic_share

/**
 * Reusable Composable: ProfileStatsRow
 *
 * Menampilkan statistik profil dalam tata letak horizontal (Row) dengan Card putih bersih
 * dan aksen teks oranye.
 */
@Composable
fun ProfileStatsRow(
    projectsCount: String = "18+",
    experienceYears: String = "3 Thn",
    ratingScore: String = "4.9 ★",
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        StatItem(label = "Proyek", value = projectsCount, modifier = Modifier.weight(1f))
        StatItem(label = "Pengalaman", value = experienceYears, modifier = Modifier.weight(1f))
        StatItem(label = "Rating", value = ratingScore, modifier = Modifier.weight(1f))
    }
}

@Composable
private fun StatItem(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = SurfaceWhite
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        border = BorderStroke(1.dp, OrangeBorder.copy(alpha = 0.5f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                color = OrangePrimary
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = label,
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium,
                color = TextSecondary
            )
        }
    }
}

/**
 * Reusable Composable: SkillChipsList
 *
 * Menampilkan daftar keahlian/minat dalam chip oranye lembut.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SkillChipsList(
    skills: List<String>,
    modifier: Modifier = Modifier
) {
    FlowRow(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        skills.forEach { skill ->
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = OrangeContainer,
                border = BorderStroke(1.dp, OrangeBorder.copy(alpha = 0.6f))
            ) {
                Text(
                    text = skill,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = OrangeDark,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                )
            }
        }
    }
}

/**
 * Reusable Composable: ProfileActionButtons
 *
 * Menampilkan baris tombol tindakan:
 * - Tombol Utama (Button warna oranye solid dengan teks putih)
 * - Tombol Sekunder (OutlinedButton warna putih dengan border oranye)
 */
@Composable
fun ProfileActionButtons(
    onContactClick: () -> Unit,
    onShareClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Tombol Utama: Hubungi Saya (Oranye dominan)
        Button(
            onClick = onContactClick,
            modifier = Modifier
                .weight(1f)
                .height(48.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = OrangePrimary,
                contentColor = SurfaceWhite
            ),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 3.dp)
        ) {
            Icon(
                painter = painterResource(Res.drawable.ic_email),
                contentDescription = null,
                tint = SurfaceWhite,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Hubungi",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
        }

        // Tombol Sekunder: Bagikan Profil (Putih dengan aksen garis oranye)
        OutlinedButton(
            onClick = onShareClick,
            modifier = Modifier
                .weight(1f)
                .height(48.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = SurfaceWhite,
                contentColor = OrangePrimary
            ),
            border = BorderStroke(1.5.dp, OrangePrimary)
        ) {
            Icon(
                painter = painterResource(Res.drawable.ic_share),
                contentDescription = null,
                tint = OrangePrimary,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Bagikan",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
