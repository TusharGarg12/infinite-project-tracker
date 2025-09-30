package com.example.infiniteprojecttracker

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "task_nodes")
data class TaskNode(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val description: String,
    val positionX: Float = 0f,
    val positionY: Float = 0f,
    val status: String = "To Do",
    val riskScore: Int = 0,
    val richPropertiesJson: String? = null
)
