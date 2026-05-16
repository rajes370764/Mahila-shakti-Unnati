package com.mahila.shakti.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "sync_queue")
data class SyncQueueEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val operationType: String, // "INSERT", "UPDATE", "DELETE"
    val entityName: String, // "MEMBER", "LOAN", "SAVINGS"
    val payload: String, // JSON representation of the entity
    val createdAt: Long = System.currentTimeMillis(),
    val syncStatus: String = "PENDING" // "PENDING", "COMPLETED", "FAILED"
)
