package com.mahila.shakti.ui.screens.dashboard

import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.mahila.shakti.domain.model.GroupSummary
import com.mahila.shakti.domain.model.Loan
import com.mahila.shakti.ui.theme.Green40
import com.mahila.shakti.ui.theme.Purple40
import com.mahila.shakti.ui.theme.Purple90
import com.mahila.shakti.util.Formatter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    onNavigateToMembers: () -> Unit,
    onNavigateToSavings: () -> Unit,
    onNavigateToLoans: () -> Unit,
    viewModel: DashboardViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Mahila Shakti Unnati", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text("Digital Accountant", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f))
                    }
                },
                actions = {
                    IconButton(onClick = {
                        val summary = state.summary
                        val text = buildShareText(summary, state.activeLoans)
                        val intent = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(Intent.EXTRA_TEXT, text)
                        }
                        context.startActivity(Intent.createChooser(intent, "Share via"))
                    }) {
                        Icon(Icons.Filled.Share, contentDescription = "Share Summary", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Purple40,
                    titleContentColor = Color.White
                )
            )
        }
    ) { padding ->
        if (state.isLoading) {
            Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
            return@Scaffold
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Summary hero card
            item { SummaryHeroCard(state.summary) }

            // Quick action grid
            item {
                Text("Quick Actions", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    QuickActionCard(
                        modifier = Modifier.weight(1f),
                        icon = Icons.Filled.Groups,
                        label = "Members",
                        count = "${state.summary.activeMemberCount} active",
                        color = Purple40,
                        onClick = onNavigateToMembers
                    )
                    QuickActionCard(
                        modifier = Modifier.weight(1f),
                        icon = Icons.Filled.Savings,
                        label = "Savings",
                        count = "Record entry",
                        color = Green40,
                        onClick = onNavigateToSavings
                    )
                    QuickActionCard(
                        modifier = Modifier.weight(1f),
                        icon = Icons.Filled.AccountBalance,
                        label = "Loans",
                        count = "${state.activeLoans.size} active",
                        color = MaterialTheme.colorScheme.tertiary,
                        onClick = onNavigateToLoans
                    )
                }
            }

            // Active loans section
            if (state.activeLoans.isNotEmpty()) {
                item {
                    Text("Active Loans", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                }
                items(state.activeLoans) { loan ->
                    ActiveLoanCard(loan)
                }
            }
        }
    }
}

@Composable
private fun SummaryHeroCard(summary: GroupSummary) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.linearGradient(listOf(Purple40, Color(0xFF9C27B0))))
                .padding(20.dp)
        ) {
            Column {
                Text("Group Capital", style = MaterialTheme.typography.labelLarge, color = Color.White.copy(alpha = 0.8f))
                Text(
                    Formatter.formatCurrency(summary.availableFund),
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Spacer(Modifier.height(20.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    SummaryStatItem("Total Savings", Formatter.formatCurrencyShort(summary.totalSavings), Color.White)
                    SummaryStatItem("Loans Out", Formatter.formatCurrencyShort(summary.totalOutstandingLoans), Color(0xFFFFCDD2))
                    SummaryStatItem("Members", "${summary.activeMemberCount}", Color(0xFFB3E5FC))
                }
            }
        }
    }
}

@Composable
private fun SummaryStatItem(label: String, value: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = color)
        Text(label, style = MaterialTheme.typography.labelSmall, color = Color.White.copy(alpha = 0.7f))
    }
}

@Composable
private fun QuickActionCard(
    modifier: Modifier = Modifier,
    icon: ImageVector,
    label: String,
    count: String,
    color: Color,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier,
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.1f))
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(icon, contentDescription = label, tint = color, modifier = Modifier.size(32.dp))
            Spacer(Modifier.height(6.dp))
            Text(label, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold, color = color)
            Text(count, style = MaterialTheme.typography.labelSmall, color = color.copy(alpha = 0.7f))
        }
    }
}

@Composable
private fun ActiveLoanCard(loan: Loan) {
    val progress = (loan.amountRepaid / loan.totalRepayable).toFloat().coerceIn(0f, 1f)
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(loan.memberName, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                Text(Formatter.formatCurrency(loan.outstanding), style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.error)
            }
            Spacer(Modifier.height(4.dp))
            Text("Principal: ${Formatter.formatCurrency(loan.principal)} @ ${loan.interestRate}% p.a.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier.fillMaxWidth(),
                color = Green40
            )
            Spacer(Modifier.height(4.dp))
            Text("${(progress * 100).toInt()}% repaid", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

private fun buildShareText(summary: GroupSummary, loans: List<Loan>): String = buildString {
    appendLine("📊 *Mahila Shakti Unnati — Group Summary*")
    appendLine("─────────────────────")
    appendLine("💰 Total Savings:  ${Formatter.formatCurrency(summary.totalSavings)}")
    appendLine("🏦 Loans Issued:   ${Formatter.formatCurrency(summary.totalOutstandingLoans)}")
    appendLine("✅ Group Capital:  ${Formatter.formatCurrency(summary.availableFund)}")
    appendLine("👥 Active Members: ${summary.activeMemberCount}")
    if (loans.isNotEmpty()) {
        appendLine("─────────────────────")
        appendLine("📋 *Active Loans*")
        loans.forEach { appendLine("• ${it.memberName}: ${Formatter.formatCurrency(it.outstanding)} outstanding") }
    }
    appendLine("─────────────────────")
    appendLine("_Generated by Mahila-Shakti Unnati App_")
}
