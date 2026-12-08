package com.amineva.datalens.mobile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import org.jetbrains.compose.ui.tooling.preview.Preview

private val Midnight = Color(0xFF101827)
private val Panel = Color(0xFF1B2738)
private val Muted = Color(0xFF9AA9BA)
private val Accent = Color(0xFF39C6B3)

@Composable
fun DataLensApp() {
    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Midnight
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp, vertical = 32.dp),
                verticalArrangement = Arrangement.spacedBy(22.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "DATALENS",
                            color = Color.White,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 2.sp
                        )
                        Text(
                            text = "PERSONAL SECURITY COMPANION",
                            color = Muted,
                            fontSize = 10.sp,
                            letterSpacing = 1.4.sp
                        )
                    }
                    Spacer(Modifier.weight(1f))
                    Box(
                        modifier = Modifier
                            .background(Panel, RoundedCornerShape(50))
                            .padding(horizontal = 12.dp, vertical = 8.dp)
                    ) {
                        Text("MOBILE", color = Accent, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                    }
                }

                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Your digital safety,", color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.SemiBold)
                    Text("connected.", color = Accent, fontSize = 27.sp, fontWeight = FontWeight.SemiBold)
                    Text(
                        "A personal view of your protection and connected security services.",
                        color = Muted,
                        fontSize = 14.sp,
                        lineHeight = 21.sp
                    )
                }

                StatusPanel()

                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("YOUR SECURITY", color = Muted, fontSize = 11.sp, letterSpacing = 1.5.sp)
                    FeatureCard("Personal Digital Protection", "Privacy and device-protection status")
                    FeatureCard("Network Intelligence", "Connection and network security insights")
                    FeatureCard("Alerts & Reports", "Review verified events and notifications")
                }

                Spacer(Modifier.weight(1f))
                Text(
                    "Setup foundation • Live protection is not yet connected",
                    color = Muted,
                    fontSize = 11.sp
                )
            }
        }
    }
}

@Composable
private fun StatusPanel() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Panel, RoundedCornerShape(18.dp))
            .padding(18.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
            Text("APPLICATION STATUS", color = Muted, fontSize = 10.sp, letterSpacing = 1.2.sp)
            Text("Ready for setup", color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.SemiBold)
            Text("No monitoring data has been collected.", color = Muted, fontSize = 12.sp)
        }
        Spacer(Modifier.weight(1f))
        Box(
            modifier = Modifier
                .background(Accent.copy(alpha = 0.15f), RoundedCornerShape(50))
                .padding(horizontal = 10.dp, vertical = 6.dp)
        ) {
            Text("INITIAL", color = Accent, fontSize = 10.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun FeatureCard(title: String, description: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Panel, RoundedCornerShape(16.dp))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Text(title, color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
        Text(description, color = Muted, fontSize = 12.sp)
    }
}


@Preview
@Composable
private fun DataLensDashboardPreview() {
    DataLensApp()
}
