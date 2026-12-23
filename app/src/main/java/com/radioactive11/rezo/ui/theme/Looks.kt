package com.radioactive11.rezo.ui.theme

import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.graphics.Color

/** Looks and sound choices from Now Playing's menu. They go back to the defaults after a restart. */
object Looks {
    val themes = listOf("Orange" to null, "Blue" to Color(0xFF3D9BFF), "Pink" to Color(0xFFFF4F8B), "Green" to Color(0xFF35D07F), "Purple" to Color(0xFFB07CFF))
    val lyricStyles = listOf("Classic" to 1f, "Large" to 1.25f, "Compact" to 0.85f, "Glass" to 1f)
    val theme = mutableStateOf(0)
    val lyrics = mutableStateOf(0)
    val bass = mutableStateOf(false)
    val vocal = mutableStateOf(false)
}
