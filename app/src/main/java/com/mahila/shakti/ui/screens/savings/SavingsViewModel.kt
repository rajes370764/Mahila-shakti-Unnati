package com.mahila.shakti.ui.screens.savings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mahila.shakti.data.repository.MemberRepository
import com.mahila.shakti.data.repository.SavingsRepository
import com.mahila.shakti.domain.model.Member
import com.mahila.shakti.domain.model.SavingsEntry
import com.mahila.shakti.domain.model.SavingsStatus
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SavingsEntryRow(val member: Member, var status: SavingsStatus = SavingsStatus.PAID)

data class SavingsUiState(
    val rows: List<SavingsEntryRow> = emptyList(),
    val weeklyAmount: String = "100",
    val isSaving: Boolean = false,
    val savedSuccessfully: Boolean = false,
    val isLoading: Boolean = true
)

@HiltViewModel
class SavingsViewModel @Inject constructor(
    private val memberRepo: MemberRepository,
    private val savingsRepo: SavingsRepository
) : ViewModel() {

    private val _state = MutableStateFlow(SavingsUiState())
    val state = _state.asStateFlow()

    init {
        viewModelScope.launch {
            memberRepo.getAllActiveMembers().collect { members ->
                _state.update { s ->
                    s.copy(
                        rows = members.map { SavingsEntryRow(it) },
                        isLoading = false
                    )
                }
            }
        }
    }

    fun toggleStatus(memberId: Int) {
        _state.update { s ->
            s.copy(rows = s.rows.map { row ->
                if (row.member.memberId == memberId)
                    row.copy(status = if (row.status == SavingsStatus.PAID) SavingsStatus.PENDING else SavingsStatus.PAID)
                else row
            })
        }
    }

    fun setWeeklyAmount(v: String) = _state.update { it.copy(weeklyAmount = v) }

    fun saveMeeting() {
        val s = _state.value
        val amount = s.weeklyAmount.toDoubleOrNull() ?: return
        _state.update { it.copy(isSaving = true) }
        viewModelScope.launch {
            val now = System.currentTimeMillis()
            s.rows.forEach { row ->
                savingsRepo.saveEntry(
                    SavingsEntry(
                        memberId = row.member.memberId,
                        meetingDate = now,
                        amount = amount,
                        status = row.status
                    )
                )
            }
            _state.update { it.copy(isSaving = false, savedSuccessfully = true) }
        }
    }
}
