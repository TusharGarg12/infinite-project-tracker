package com.example.infiniteprojecttracker

data class GraphState(
    val nodes: List<TaskNode>,
    val edges: List<DependencyEdge>
)