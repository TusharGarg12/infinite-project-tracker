package com.example.infiniteprojecttracker

import androidx.compose.ui.geometry.Offset
import kotlinx.coroutines.Dispatchers


class LayoutEngine(private val taskRepository: TaskRepository) {

    // Must be called from a CoroutineScope (e.g., ViewModel)
    fun runForceDirectedLayout(graphState: GraphState) {
        // Offload all heavy calculation to a background thread [6, 5]
        scope.launch(Dispatchers.Default) {

            // 1. Initialize LayoutNodes based on the current TaskNode positions
            val layoutNodes = graphState.nodes.map { node ->
                LayoutNode(node.id, Offset(node.positionX, node.positionY))
            }.associateBy { it.id }

            // 2. Iterate the simulation until a stable position is found
            repeat(MAX_ITERATIONS) {
                // Calculate Repulsive Forces (Coulomb's Law simulation)
                // All nodes push all other nodes apart [4]
                calculateRepulsiveForces(layoutNodes)

                // Calculate Attractive Forces (Hooke's Law simulation)
                // Edges pull connected nodes together [4]
                calculateAttractiveForces(layoutNodes, graphState.edges)

                // 3. Update node positions and velocity
                updatePositions(layoutNodes)
            }

            // 4. Update persistence: After convergence, save new positions to DB
            layoutNodes.values.forEach { finalNode ->
                taskRepository.updateNodePosition(
                    finalNode.id,
                    finalNode.position.x,
                    finalNode.position.y
                )
            }
            // Notify UI to redraw with the new, organized positions
            //...
        }
    }
}

