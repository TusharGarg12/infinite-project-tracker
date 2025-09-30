package com.example.infiniteprojecttracker

// This interface defines the contract for data operations
interface TaskRepository {
    suspend fun insertNode(node: TaskNode): Long // Returns the new node's ID
    suspend fun getAllNodes(): List<TaskNode>
    suspend fun insertEdge(edge: DependencyEdge)
    //... other CRUD operations
}

// The actual Room implementation will live here, implementing this interface
// and talking directly to the DAO (Data Access Object) we would set up
// for TaskNode and DependencyEdge.