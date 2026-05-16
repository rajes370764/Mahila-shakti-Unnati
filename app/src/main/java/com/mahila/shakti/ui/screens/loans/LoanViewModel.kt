package com.mahila.shakti.ui.screens.loans

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mahila.shakti.data.repository.LoanRepository
import com.mahila.shakti.data.repository.MemberRepository
import com.mahila.shakti.domain.model.Loan
import com.mahila.shakti.domain.model.LoanStatus
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

// ─── Loan List ─────────────────────────────────────────────────────────────

data class LoanListUiState(
    val loans: List<Loan> = emptyList(),
    val filter: LoanFilter = LoanFilter.ALL,
    val isLoading: Boolean = true
)

enum class LoanFilter { ALL, ACTIVE, CLOSED }

@HiltViewModel
class LoanListViewModel @Inject constructor(
    loanRepo: LoanRepository
) : ViewModel() {

    private val _filter = MutableStateFlow(LoanFilter.ALL)

    val uiState: StateFlow<LoanListUiState> = combine(
        loanRepo.getAllLoans(), _filter
    ) { loans, filter ->
        val filtered = when (filter) {
            LoanFilter.ALL    -> loans
            LoanFilter.ACTIVE -> loans.filter { it.status == LoanStatus.ACTIVE }
            LoanFilter.CLOSED -> loans.filter { it.status == LoanStatus.CLOSED }
        }
        LoanListUiState(loans = filtered, filter = filter, isLoading = false)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), LoanListUiState())

    fun setFilter(f: LoanFilter) { _filter.value = f }
}

// ─── Add Loan ──────────────────────────────────────────────────────────────

data class AddLoanUiState(
    val memberName: String = "",
    val amount: String = "",
    val rate: String = "12",
    val termMonths: String = "6",
    val amountError: String? = null,
    val rateError: String? = null,
    val termError: String? = null,
    val isBlocked: Boolean = false,
    val isSaving: Boolean = false,
    val savedSuccessfully: Boolean = false,
    val isLoading: Boolean = true
)

@HiltViewModel
class AddLoanViewModel @Inject constructor(
    private val memberRepo: MemberRepository,
    private val loanRepo: LoanRepository
) : ViewModel() {

    private val _state = MutableStateFlow(AddLoanUiState())
    val state = _state.asStateFlow()

    fun load(memberId: Int) {
        viewModelScope.launch {
            val member = memberRepo.getMemberById(memberId)
            val canLoan = loanRepo.canIssueLoan(memberId)
            _state.update { it.copy(memberName = member?.name ?: "", isBlocked = !canLoan, isLoading = false) }
        }
    }

    fun setAmount(v: String) = _state.update { it.copy(amount = v, amountError = null) }
    fun setRate(v: String) = _state.update { it.copy(rate = v, rateError = null) }
    fun setTerm(v: String) = _state.update { it.copy(termMonths = v, termError = null) }

    fun issueLoan(memberId: Int) {
        val s = _state.value
        val amtErr = if (s.amount.toDoubleOrNull()?.let { it > 0 } != true) "Enter a valid amount" else null
        val rateErr = if (s.rate.toDoubleOrNull()?.let { it in 0.01..100.0 } != true) "Enter rate between 0.01 and 100" else null
        val termErr = if (s.termMonths.toIntOrNull()?.let { it in 1..60 } != true) "Enter term between 1 and 60 months" else null
        if (amtErr != null || rateErr != null || termErr != null) {
            _state.update { it.copy(amountError = amtErr, rateError = rateErr, termError = termErr) }
            return
        }
        viewModelScope.launch {
            if (!loanRepo.canIssueLoan(memberId)) {
                _state.update { it.copy(isBlocked = true) }
                return@launch
            }
            _state.update { it.copy(isSaving = true) }
            loanRepo.issueLoan(
                Loan(
                    memberId = memberId,
                    principal = s.amount.toDouble(),
                    interestRate = s.rate.toDouble(),
                    issueDate = System.currentTimeMillis(),
                    termMonths = s.termMonths.toInt(),
                    status = com.mahila.shakti.domain.model.LoanStatus.ACTIVE
                )
            )
            _state.update { it.copy(isSaving = false, savedSuccessfully = true) }
        }
    }
}
