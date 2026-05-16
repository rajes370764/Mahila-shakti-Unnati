package com.mahila.shakti.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "members")
data class MemberEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val phone: String,
    val village: String = "",
    val address: String = "",
    val photoUri: String? = null,
    val joiningDate: Long = System.currentTimeMillis(),
    val isActive: Boolean = true
)
