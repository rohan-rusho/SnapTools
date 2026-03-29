package com.ap34p6u6ltra.snaptools.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "history")
data class HistoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val toolName: String,
    val result: String,
    val timestamp: Long,
    val category: String
)