package com.mahila.shakti.ui.screens.members

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mahila.shakti.data.repository.LoanRepository
import com.mahila.shakti.data.repository.MemberRepository
import com.mahila.shakti.data.repository.SavingsRepository
import com.mahila.shakti.domain.model.Member
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class MemberListUiState(
    val members: List<Member> = emptyList(),
    val searchQuery: String = "",
    val isLoading: Boolean = true
)

@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
class MemberListViewModel @Inject constructor(
    private val memberRepo: MemberRepository,
    private val savingsRepo: SavingsRepository,
    private val loanRepo: LoanRepository
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    val uiState: StateFlow<MemberListUiState> = _searchQuery
        .debounce(300)
        .flatMapLatest { query ->
            if (query.isBlank()) memberRepo.getAllActiveMembers()
            else memberRepo.searchMembers(query)
        }
        .map { members ->
            MemberListUiState(members = members, searchQuery = _searchQuery.value, isLoading = false)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), MemberListUiState())

    fun setSearchQuery(q: String) { _searchQuery.value = q }
}

// ─── Add / Edit ViewModel ──────────────────────────────────────────────────

data class AddEditUiState(
    val name: String = "",
    val phone: String = "",
    val address: String = "",
    val nameError: String? = null,
    val phoneError: String? = null,
    val isSaving: Boolean = false,
    val savedSuccessfully: Boolean = false
)

@HiltViewModel
class AddEditMemberViewModel @Inject constructor(
    private val memberRepo: MemberRepository
) : ViewModel() {

    private val _state = MutableStateFlow(AddEditUiState())
    val state = _state.asStateFlow()

    fun loadMember(id: Int) {
        viewModelScope.launch {
            val member = memberRepo.getMemberById(id) ?: return@launch
            _state.update { it.copy(name = member.name, phone = member.phone, address = member.address) }
        }
    }

    fun setName(v: String) = _state.update { it.copy(name = v, nameError = null) }
    fun setPhone(v: String) = _state.update { it.copy(phone = v, phoneError = null) }
    fun setAddress(v: String) = _state.update { it.copy(address = v) }

    fun save(memberId: Int?) {
        val s = _state.value
        val nameErr = if (s.name.trim().length < 2) "Name must be at least 2 characters" else null
        val phoneErr = if (!s.phone.matches(Regex("^[6-9]\\d{9}$"))) "Enter a valid 10-digit mobile number" else null
        if (nameErr != null || phoneErr != null) {
            _state.update { it.copy(nameError = nameErr, phoneError = phoneErr) }
            return
        }
        viewModelScope.launch {
            _state.update { it.copy(isSaving = true) }
            val member = Member(memberId = memberId ?: 0, name = s.name.trim(), phone = s.phone.trim(), address = s.address.trim())
            if (memberId == null) memberRepo.saveMember(member) else memberRepo.updateMember(member)
            _state.update { it.copy(isSaving = false, savedSuccessfully = true) }
        }
    }
}

// ─── Detail ViewModel ──────────────────────────────────────────────────────

data class MemberDetailUiState(
    val member: Member? = null,
    val totalSavings: Double = 0.0,
    val pendingWeeks: Int = 0,
    val hasActiveLoan: Boolean = false,
    val isLoading: Boolean = true
)

@HiltViewModel
class MemberDetailViewModel @Inject constructor(
    private val memberRepo: MemberRepository,
    private val savingsRepo: SavingsRepository,
    private val loanRepo: LoanRepository
) : ViewModel() {

    private val _memberId = MutableStateFlow(0)

    val uiState: StateFlow<MemberDetailUiState> = _memberId
        .filter { it > 0 }
        .flatMapLatest { id ->
            combine(
                savingsRepo.getMemberTotalSavings(id),
                savingsRepo.getPendingWeeksCount(id),
                loanRepo.getLoansForMember(id)
            ) { savings, pending, loans ->
                val member = memberRepo.getMemberById(id)
                MemberDetailUiState(
                    member = member,
                    totalSavings = savings,
                    pendingWeeks = pending,
                    hasActiveLoan = loans.any { it.status.name == "ACTIVE" },
                    isLoading = false
                )
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), MemberDetailUiState())

    fun loadMember(id: Int) { _memberId.value = id }

    fun deactivateMember(id: Int) {
        viewModelScope.launch { memberRepo.deactivateMember(id) }
    }
}
