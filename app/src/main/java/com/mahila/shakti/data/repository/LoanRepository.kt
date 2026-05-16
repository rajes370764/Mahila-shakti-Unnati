package com.mahila.shakti.data.repository

import com.mahila.shakti.data.local.dao.LoanDao
import com.mahila.shakti.data.local.entity.LoanEntity
import com.mahila.shakti.domain.model.Loan
import com.mahila.shakti.domain.model.LoanStatus
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LoanRepository @Inject constructor(
    private val dao: LoanDao,
    private val memberDao: com.mahila.shakti.data.local.dao.MemberDao
) {
    fun getAllLoans(): Flow<List<Loan>> = dao.getAllLoans().map { entities ->
        entities.map { entity ->
            val name = memberDao.getMemberNameById(entity.memberId) ?: "Unknown"
            entity.toDomain().copy(memberName = name)
        }
    }

    fun getActiveLoans(): Flow<List<Loan>> = dao.getAllLoans().map { entities ->
        entities.filter { !it.isRepaid }.map { entity ->
            val name = memberDao.getMemberNameById(entity.memberId) ?: "Unknown"
            entity.toDomain().copy(memberName = name)
        }
    }

    fun getTotalOutstandingLoans(): Flow<Double> = getActiveLoans().map { loans ->
        loans.sumOf { it.outstanding }
    }

    fun getLoansForMember(memberId: Int): Flow<List<Loan>> = dao.getAllLoans().map { entities ->
        val name = memberDao.getMemberNameById(memberId) ?: "Unknown"
        entities.filter { it.memberId == memberId }.map { it.toDomain().copy(memberName = name) }
    }

    suspend fun canIssueLoan(memberId: Int): Boolean {
        // Implementation logic: member can have only one active loan
        val activeLoans = dao.getAllLoansOnce().filter { it.memberId == memberId && !it.isRepaid }
        return activeLoans.isEmpty()
    }

    suspend fun issueLoan(loan: Loan) {
        dao.insert(loan.toEntity())
    }

    private fun LoanEntity.toDomain() = Loan(
        loanId = id,
        memberId = memberId,
        principal = amount,
        interestRate = interestRate,
        issueDate = startDate,
        termMonths = durationMonths,
        amountRepaid = amountRepaid,
        status = if (isRepaid) LoanStatus.CLOSED else LoanStatus.ACTIVE
    )

    private fun Loan.toEntity() = LoanEntity(
        id = loanId,
        memberId = memberId,
        amount = principal,
        interestRate = interestRate,
        startDate = issueDate,
        durationMonths = termMonths,
        amountRepaid = amountRepaid,
        isRepaid = status == LoanStatus.CLOSED
    )
}
