package com.mahila.shakti.ui.screens.onboarding

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Savings
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.mahila.shakti.ui.theme.Purple40
import com.mahila.shakti.ui.theme.Purple90

data class OnboardingPage(
    val icon: ImageVector,
    val title: String,
    val subtitle: String
)

@Composable
fun OnboardingScreen(onContinue: () -> Unit) {
    val pages = listOf(
        OnboardingPage(Icons.Filled.Groups,    "Mahila Shakti Unnati",    "Your group's digital accountant.\nTrack savings, manage loans, stay transparent."),
        OnboardingPage(Icons.Filled.Savings,   "Weekly Savings",         "Record every member's weekly contribution instantly. No more register errors."),
        OnboardingPage(Icons.Filled.TrendingUp,"Loans & Interest",       "Issue loans, calculate simple interest automatically, and track every repayment.")
    )

    var currentPage by remember { mutableIntStateOf(0) }
    val scale by animateFloatAsState(if (currentPage == pages.size - 1) 1.1f else 1f, tween(300), label = "scale")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(Purple40, Purple90)))
            .systemBarsPadding()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.weight(1f))

        // Icon
        Box(
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
                .background(Color.White.copy(alpha = 0.2f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = pages[currentPage].icon,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(64.dp)
            )
        }

        Spacer(Modifier.height(40.dp))

        Text(
            text = pages[currentPage].title,
            style = MaterialTheme.typography.headlineMedium,
            color = Color.White,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(16.dp))

        Text(
            text = pages[currentPage].subtitle,
            style = MaterialTheme.typography.bodyLarge,
            color = Color.White.copy(alpha = 0.85f),
            textAlign = TextAlign.Center,
            lineHeight = MaterialTheme.typography.bodyLarge.lineHeight
        )

        Spacer(Modifier.weight(1f))

        // Page indicators
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            pages.indices.forEach { i ->
                Box(
                    modifier = Modifier
                        .height(8.dp)
                        .width(if (i == currentPage) 24.dp else 8.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(if (i == currentPage) Color.White else Color.White.copy(alpha = 0.4f))
                )
            }
        }

        Spacer(Modifier.height(40.dp))

        Button(
            onClick = {
                if (currentPage < pages.size - 1) currentPage++
                else onContinue()
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .scale(scale),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.White,
                contentColor = Purple40
            )
        ) {
            Text(
                text = if (currentPage < pages.size - 1) "Next" else "Get Started",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }

        if (currentPage < pages.size - 1) {
            TextButton(onClick = onContinue) {
                Text("Skip", color = Color.White.copy(alpha = 0.7f))
            }
        } else {
            Spacer(Modifier.height(48.dp))
        }
    }
}
