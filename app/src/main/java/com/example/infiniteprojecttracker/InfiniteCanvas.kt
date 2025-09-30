package com.example.infiniteprojecttracker

import androidx.compose.foundation.gestures.rememberTransformableState
import androidx.compose.foundation.gestures.transformable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun InfiniteCanvas(
    graphState: GraphState,
    modifier: Modifier = Modifier
) {
    // 1. Manage the state (scale, offset, rotation)
    var scale by remember { mutableFloatStateOf(1f) }
    var offset by remember { mutableStateOf(Offset.Zero) }

    val state = rememberTransformableState { zoomChange, offsetChange, _ ->
        // Update the scale and offset based on touch input
        scale *= zoomChange
        offset += offsetChange
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            // 2. Apply transformations to the graphics layer for performance
            .graphicsLayer(
                scaleX = scale,
                scaleY = scale,
                translationX = offset.x,
                translationY = offset.y
            )
            // 3. Attach the transformable listener
            .transformable(state = state)
            .clipToBounds() // Ensure content stays within bounds visually
    ) {
        // --- Render Nodes and Edges here ---
        TaskRenderer(graphState.nodes)
        // EdgeRenderer(graphState.edges) // (Future Step)
    }
}
@Composable
fun TaskRenderer(nodes: List<TaskNode>) {
    nodes.forEach { node ->
        TaskCard(node = node, modifier = Modifier
            // Use.offset() to place the node based on its saved position
            .offset(x = node.positionX.dp, y = node.positionY.dp)
        )
    }
}

@Composable
fun TaskCard(node: TaskNode, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier
            .width(200.dp)
            .height(100.dp),
        //... Card styling...
    ) {
        Column(Modifier.padding(8.dp)) {
            // Display Title and Status
            Text(node.title, fontWeight = FontWeight.Bold)
            Text("Status: ${node.status}", style = MaterialTheme.typography.bodySmall)
            //... Future drag handle for manual repositioning...
        }
    }
}