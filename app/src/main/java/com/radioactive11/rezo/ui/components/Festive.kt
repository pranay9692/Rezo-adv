package com.radioactive11.rezo.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.radioactive11.rezo.data.AppPrefs
import com.radioactive11.rezo.ui.theme.rememberReduceMotion
import kotlin.math.sin

// Snow over the whole app. The time is read only while drawing, so nothing recomposes per frame,
// and the canvas takes no touches.
@Composable
fun Snowfall() {
    if (rememberReduceMotion()) return
    val time = remember { mutableLongStateOf(0L) }
    LaunchedEffect(Unit) { while (true) withFrameNanos { time.longValue = it } }
    Canvas(Modifier.fillMaxSize()) {
        val seconds = (time.longValue / 1_000_000 % 1_000_000) / 1000f
        repeat(35) { i ->
            val y = (i * 97f + seconds * (30 + i % 5 * 12) * density) % size.height
            val x = (i * 0.618f % 1f) * size.width + sin(seconds + i) * 8.dp.toPx()
            drawCircle(Color.White.copy(alpha = 0.55f), radius = (1.5f + i % 3) * density, center = Offset(x, y))
        }
    }
}

@Composable
fun FestiesDialog(onClose: () -> Unit) {
    AlertDialog(
        onDismissRequest = onClose,
        confirmButton = { TextButton(onClick = onClose) { Text("Done") } },
        title = { Text("Festies") },
        text = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("🎄 Christmas", modifier = Modifier.weight(1f))
                Switch(checked = AppPrefs.christmas, onCheckedChange = AppPrefs::updateChristmas)
            }
        },
    )
}
