package com.radioactive11.rezo.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// A rounded, see-through panel, a shade lighter than the page. A plain tint rather than a live
// blur, which would redraw on every scroll frame and use battery.
@Composable
fun GlassCard(modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    val ink = MaterialTheme.colorScheme.onSurface
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(28.dp),
        color = ink.copy(alpha = 0.08f),
        contentColor = ink,
        border = BorderStroke(1.dp, ink.copy(alpha = 0.10f)),
    ) {
        Column(content = content)
    }
}
