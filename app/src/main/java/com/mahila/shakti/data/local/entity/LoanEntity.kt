package com.mahila.shakti.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "loans")
data class LoanEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val memberId: Int,
    val amount: Double,
    val interestRate: Double,
    val startDate: Long,
    val durationMonths: Int,
    val amountRepaid: Double = 0.0,
    val isRepaid: Boolean = false
)
