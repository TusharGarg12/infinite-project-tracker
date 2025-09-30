package com.example.infiniteprojecttracker

import androidx.room.Entity
import androidx.room.ForeignKey

@Entity(
    tableName = "dependency_edges",
    // Defines the dependency pair as the composite primary key
    primaryKeys = ["fromNodeId", "toNodeId"],
    // Ensures that deleting a TaskNode also deletes its associated dependencies
    foreignKeys = [
        ForeignKey(
            entity = TaskNode::class,
            parentColumns = ["id"],
            childColumns = ["fromNodeId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = TaskNode::class,
            parentColumns = ["id"],
            childColumns = ["toNodeId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class DependencyEdge(
    val fromNodeId: Long, // ID of the source task
    val toNodeId: Long,   // ID of the dependent task
    val type: String = "MANDATORY"
)

