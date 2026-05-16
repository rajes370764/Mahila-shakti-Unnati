package com.mahila.shakti.ui.screens.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mahila.shakti.data.repository.LoanRepository
import com.mahila.shakti.data.repository.MemberRepository
import com.mahila.shakti.data.repository.SavingsRepository
import com.mahila.shakti.domain.model.GroupSummary
import com.mahila.shakti.domain.model.Loan
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import javax.inject.Inject

data class DashboardUiState(
    val summary: GroupSummary = GroupSummary(0.0, 0.0, 0),
    val activeLoans: List<Loan> = emptyList(),
    val isLoading: Boolean = true
)

@HiltViewModel
class DashboardViewModel @Inject constructor(
    memberRepo: MemberRepository,
    savingsRepo: SavingsRepository,
    loanRepo: LoanRepository
) : ViewModel() {

    val uiState: StateFlow<DashboardUiState> = combine(
        savingsRepo.getTotalGroupSavings(),
        loanRepo.getTotalOutstandingLoans(),
        memberRepo.getActiveMemberCount(),
        loanRepo.getActiveLoans()
    ) { savings, outstanding, count, loans ->
        DashboardUiState(
            summary = GroupSummary(
                totalSavings = savings,
                totalOutstandingLoans = outstanding,
                activeMemberCount = count
            ),
            activeLoans = loans,
            isLoading = false
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = DashboardUiState()
    )
}
