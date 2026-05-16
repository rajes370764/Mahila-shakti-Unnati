package com.mahila.shakti.ui.screens.loans

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.mahila.shakti.ui.theme.Green40
import com.mahila.shakti.ui.theme.Purple40
import com.mahila.shakti.util.Formatter
import com.mahila.shakti.util.InterestCalculator

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddLoanScreen(
    memberId: Int,
    onBack: () -> Unit,
    viewModel: AddLoanViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(memberId) { viewModel.load(memberId) }
    LaunchedEffect(state.savedSuccessfully) { if (state.savedSuccessfully) onBack() }

    // Live preview calculation
    val principal = state.amount.toDoubleOrNull() ?: 0.0
    val rate = state.rate.toDoubleOrNull() ?: 0.0
    val term = state.termMonths.toIntOrNull() ?: 0
    val interest = if (principal > 0 && rate > 0 && term > 0) InterestCalculator.calculateInterest(principal, rate, term) else 0.0
    val total = principal + interest
    val monthly = if (term > 0 && total > 0) total / term else 0.0

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Issue Loan") },
                navigationIcon = {
                    IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back") }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Purple40, titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Blocked state
            if (state.isBlocked) {
                Card(
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer)
                ) {
                    Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.Warning, contentDescription = null, tint = MaterialTheme.colorScheme.error)
                        Spacer(Modifier.width(12.dp))
                        Text(
                            "${state.memberName} already has an active loan. Repay existing loan before issuing a new one.",
                            color = MaterialTheme.colorScheme.onErrorContainer
                        )
                    }
                }
                return@Column
            }

            if (state.memberName.isNotBlank()) {
                Text("Issuing loan to: ${state.memberName}", style = MaterialTheme.typography.titleMedium, color = Purple40, fontWeight = FontWeight.SemiBold)
            }

            // Amount
            OutlinedTextField(
                value = state.amount,
                onValueChange = viewModel::setAmount,
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Loan Amount (₹) *") },
                leadingIcon = { Text("₹", modifier = Modifier.padding(start = 12.dp)) },
                isError = state.amountError != null,
                supportingText = { state.amountError?.let { Text(it, color = MaterialTheme.colorScheme.error) } },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                singleLine = true,
                shape = RoundedCornerShape(12.dp)
            )

            // Interest rate
            OutlinedTextField(
                value = state.rate,
                onValueChange = viewModel::setRate,
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Annual Interest Rate (%) *") },
                leadingIcon = { Icon(Icons.Filled.Percent, contentDescription = null) },
                isError = state.rateError != null,
                supportingText = { state.rateError?.let { Text(it, color = MaterialTheme.colorScheme.error) } },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                singleLine = true,
                shape = RoundedCornerShape(12.dp)
            )

            // Term
            OutlinedTextField(
                value = state.termMonths,
                onValueChange = viewModel::setTerm,
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Loan Term (months) *") },
                leadingIcon = { Icon(Icons.Filled.DateRange, contentDescription = null) },
                isError = state.termError != null,
                supportingText = { state.termError?.let { Text(it, color = MaterialTheme.colorScheme.error) } },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                shape = RoundedCornerShape(12.dp)
            )

            // Live calculation preview
            if (total > 0) {
                Card(
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Green40.copy(alpha = 0.1f))
                ) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("📊 Loan Summary", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = Green40)
                        HorizontalDivider()
                        LoanPreviewRow("Principal", Formatter.formatCurrency(principal))
                        LoanPreviewRow("Simple Interest (${rate}% × ${term} months)", Formatter.formatCurrency(interest))
                        LoanPreviewRow("Total Repayable", Formatter.formatCurrency(total), bold = true)
                        LoanPreviewRow("Monthly Instalment", Formatter.formatCurrency(monthly))
                    }
                }
            }

            Spacer(Modifier.height(8.dp))

            Button(
                onClick = { viewModel.issueLoan(memberId) },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                enabled = !state.isSaving && !state.isBlocked && !state.isLoading,
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Purple40)
            ) {
                if (state.isSaving) {
                    CircularProgressIndicator(modifier = Modifier.size(24.dp), color = Color.White)
                } else {
                    Icon(Icons.Filled.AccountBalance, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Confirm Loan", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
private fun LoanPreviewRow(label: String, value: String, bold: Boolean = false) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value, style = MaterialTheme.typography.bodySmall, fontWeight = if (bold) FontWeight.Bold else FontWeight.Normal)
    }
}
