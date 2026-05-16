package com.mahila.shakti.data.repository

import com.mahila.shakti.data.local.dao.SavingsDao
import com.mahila.shakti.data.local.entity.SavingsEntity
import com.mahila.shakti.domain.model.SavingsEntry
import com.mahila.shakti.domain.model.SavingsStatus
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SavingsRepository @Inject constructor(
    private val dao: SavingsDao
) {
    fun getAllSavings(): Flow<List<SavingsEntry>> = dao.getAllSavings().map { entities ->
        entities.map { it.toDomain() }
    }

    fun getTotalGroupSavings(): Flow<Double> = dao.getAllSavings().map { savings ->
        savings.filter { it.status == "PAID" }.sumOf { it.amount }
    }

    fun getMemberTotalSavings(memberId: Int): Flow<Double> = dao.getAllSavings().map { savings ->
        savings.filter { it.memberId == memberId && it.status == "PAID" }.sumOf { it.amount }
    }

    fun getPendingWeeksCount(memberId: Int): Flow<Int> = dao.getAllSavings().map { savings ->
        savings.count { it.memberId == memberId && it.status == "PENDING" }
    }

    suspend fun saveEntry(entry: SavingsEntry) {
        dao.insert(entry.toEntity())
    }

    private fun SavingsEntity.toDomain() = SavingsEntry(
        entryId = id,
        memberId = memberId,
        meetingDate = date,
        amount = amount,
        status = SavingsStatus.valueOf(status)
    )

    private fun SavingsEntry.toEntity() = SavingsEntity(
        id = entryId,
        memberId = memberId,
        date = meetingDate,
        amount = amount,
        status = status.name
    )
}
