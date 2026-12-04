package com.example.pertemuan3pam.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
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
import pertemuan3pam.shared.generated.resources.ic_verified

/**
 * Reusable Composable: ProfileHeader
 *
 * Displays:
 * - Header banner dengan aksen oranye lembut
 * - Foto profil circular dengan dual ring border (putih & oranye)
 * - Badge verified
 * - Nama lengkap
 * - Jabatan/peran dalam pill badge oranye minimalis
 */
@Composable
fun ProfileHeader(
    name: String,
    role: String,
    avatarPainter: Painter,
    modifier: Modifier = Modifier,
    isVerified: Boolean = true,
    tagline: String? = null
) {
    Box(
        modifier = modifier.fillMaxWidth(),
        contentAlignment = Alignment.TopCenter
    ) {
        // Decorative background top banner with smooth orange gradient
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(130.dp)
                .clip(RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp))
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFFFF8A50),
                            Color(0xFFFFB74D).copy(alpha = 0.5f),
                            Color(0xFFFFF3E0).copy(alpha = 0.15f)
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 55.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Circular Avatar Container with Box, Image, and Verified Badge
            Box(
                contentAlignment = Alignment.BottomEnd
            ) {
                // Circular Profile Image (Circular crop with orange & white border)
                Surface(
                    modifier = Modifier
                        .size(118.dp)
                        .shadow(elevation = 6.dp, shape = CircleShape)
                        .border(width = 3.dp, color = SurfaceWhite, shape = CircleShape)
                        .border(width = 5.dp, color = OrangePrimary, shape = CircleShape)
                        .clip(CircleShape),
                    color = OrangeContainer
                ) {
                    Image(
                        painter = avatarPainter,
                        contentDescription = "Foto Profil $name",
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(CircleShape),
                        contentScale = ContentScale.Crop
                    )
                }

                // Verified Badge
                if (isVerified) {
                    Box(
                        modifier = Modifier
                            .offset(x = (-4).dp, y = (-4).dp)
                            .size(28.dp)
                            .shadow(elevation = 3.dp, shape = CircleShape)
                            .background(SurfaceWhite, CircleShape)
                            .border(1.5.dp, OrangePrimary, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            painter = painterResource(Res.drawable.ic_verified),
                            contentDescription = "Profil Terverifikasi",
                            tint = OrangePrimary,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Nama Profil
            Text(
                text = name,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(6.dp))

            // Role / Pekerjaan dalam Pill Chip Oranye Minimalis
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = OrangeContainer,
                border = androidx.compose.foundation.BorderStroke(1.dp, OrangeBorder)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Dot aksen oranye aktif
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .background(OrangePrimary, CircleShape)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = role,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = OrangeDark
                    )
                }
            }

            // Tagline / Subtitle Singkat
            if (tagline != null) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = tagline,
                    fontSize = 13.sp,
                    color = TextSecondary,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 32.dp)
                )
            }
        }
    }
}
