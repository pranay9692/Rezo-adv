package com.radioactive11.rezo.player

import android.media.audiofx.BassBoost
import android.media.audiofx.Equalizer
import com.radioactive11.rezo.data.AppPrefs

// Bass and vocal boost on the player's own audio. Effects only exist while one is switched on, so
// they cost no battery otherwise. Some phones don't offer them; then nothing happens.
object SoundBoost {
    private var sessionId = 0
    private var bass: BassBoost? = null
    private var equalizer: Equalizer? = null

    fun attach(id: Int) {
        if (id == sessionId) return
        release()
        sessionId = id
        refresh()
    }

    fun refresh() {
        release()
        if (sessionId == 0) return
        if (AppPrefs.bassBoost) {
            bass = runCatching {
                BassBoost(0, sessionId).apply {
                    setStrength(700)
                    enabled = true
                }
            }.getOrNull()
        }
        if (AppPrefs.vocalBoost) {
            equalizer = runCatching {
                Equalizer(0, sessionId).apply {
                    val top = bandLevelRange[1]
                    for (i in 0 until numberOfBands) {
                        val band = i.toShort()
                        // Centre frequencies come in millihertz; voices sit around 1 to 4 kHz.
                        val hz = getCenterFreq(band) / 1000
                        if (hz in 700..4500) setBandLevel(band, (top / 3).toShort())
                    }
                    enabled = true
                }
            }.getOrNull()
        }
    }

    private fun release() {
        runCatching { bass?.release() }
        runCatching { equalizer?.release() }
        bass = null
        equalizer = null
    }
}
