package com.mahila.shakti.data.local

import androidx.room.TypeConverter
import com.mahila.shakti.domain.model.LoanStatus
import com.mahila.shakti.domain.model.SavingsStatus

class Converters {
    @TypeConverter
    fun fromLoanStatus(value: LoanStatus): String = value.name

    @TypeConverter
    fun toLoanStatus(value: String): LoanStatus = LoanStatus.valueOf(value)

    @TypeConverter
    fun fromSavingsStatus(value: SavingsStatus): String = value.name

    @TypeConverter
    fun toSavingsStatus(value: String): SavingsStatus = SavingsStatus.valueOf(value)
}
