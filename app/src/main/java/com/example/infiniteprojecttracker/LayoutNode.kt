package com.example.infiniteprojecttracker

import androidx.compose.ui.geometry.Offset

data class LayoutNode(
    val id: Long,
    var position: Offset, // Current calculated position
    var velocity: Offset = Offset.Zero,
    var force: Offset = Offset.Zero
)