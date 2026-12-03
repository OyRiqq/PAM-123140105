package com.example.pertemuan3pam.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pertemuan3pam.theme.OrangeBorder
import com.example.pertemuan3pam.theme.OrangeContainer
import com.example.pertemuan3pam.theme.OrangeDark
import com.example.pertemuan3pam.theme.OrangePrimary
import com.example.pertemuan3pam.theme.OrangeTint
import com.example.pertemuan3pam.theme.TextPrimary
import com.example.pertemuan3pam.theme.TextSecondary

/**
 * Reusable Composable: InfoItem
 *
 * Digunakan untuk menampilkan item informasi seperti Email, Phone, Location, dsb.
 * Menggunakan perpaduan Row, Box, Icon, dan Column teks dengan skema warna putih-oranye minimalis.
 */
@Composable
fun InfoItem(
    icon: Painter,
    label: String,
    value: String,
    modifier: Modifier = Modifier,
    actionBadge: String? = null,
    onClick: (() -> Unit)? = null
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .then(
                if (onClick != null) {
                    Modifier
                        .clip(RoundedCornerShape(14.dp))
                        .clickable { onClick() }
                } else Modifier
            ),
        color = Color.Transparent
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 10.dp, horizontal = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Kotak background icon dengan warna oranye lembut
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .background(
                        color = OrangeContainer,
                        shape = RoundedCornerShape(14.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = icon,
                    contentDescription = label,
                    tint = OrangePrimary,
                    modifier = Modifier.size(22.dp)
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            // Kolom Label dan Nilai Informasi
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = label,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = TextSecondary
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = value,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = TextPrimary
                )
            }

            // Optional action badge (e.g. "Salin", "Hubungi", "Buka")
            if (actionBadge != null) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = OrangeTint,
                    border = androidx.compose.foundation.BorderStroke(1.dp, OrangeBorder.copy(alpha = 0.7f))
                ) {
                    Text(
                        text = actionBadge,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = OrangeDark,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }
        }
    }
}
