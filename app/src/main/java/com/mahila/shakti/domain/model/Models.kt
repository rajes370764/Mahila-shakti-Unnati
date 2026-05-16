package com.mahila.shakti.domain.model

data class Member(
    val memberId: Int = 0,
    val name: String,
    val phone: String,
    val address: String = "",
    val joiningDate: Long = System.currentTimeMillis(),
    val photoUri: String? = null,
    val isActive: Boolean = true,
    // Computed from related data
    val totalSavings: Double = 0.0,
    val pendingWeeks: Int = 0,
    val hasActiveLoan: Boolean = false
)

data class SavingsEntry(
    val entryId: Int = 0,
    val memberId: Int,
    val meetingDate: Long,
    val amount: Double,
    val status: SavingsStatus
)

enum class SavingsStatus { PAID, PENDING }

data class Loan(
    val loanId: Int = 0,
    val memberId: Int,
    val memberName: String = "",
    val principal: Double,
    val interestRate: Double,
    val issueDate: Long,
    val termMonths: Int,
    val amountRepaid: Double = 0.0,
    val status: LoanStatus
) {
    val totalInterest: Double
        get() = (principal * interestRate * (termMonths / 12.0)) / 100.0

    val totalRepayable: Double
        get() = principal + totalInterest

    val outstanding: Double
        get() = (totalRepayable - amountRepaid).coerceAtLeast(0.0)
}

enum class LoanStatus { ACTIVE, CLOSED }

data class GroupSummary(
    val totalSavings: Double,
    val totalOutstandingLoans: Double,
    val activeMemberCount: Int,
    val availableFund: Double = totalSavings - totalOutstandingLoans
)
