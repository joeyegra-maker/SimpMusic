package com.maxrave.simpmusic.automix

/**
 * Zenith AutoMix controller.
 *
 * NOTE: This is a crossfade-based implementation for now. True beat-matched
 * AutoMix (BPM/key/energy detection, time-stretch, bass/EQ swap) is not
 * implemented yet. The app honestly reports AutoMix as crossfade.
 */
object AutoMixManager {
    enum class Mode { SMOOTH, CLUB, CHILL }

    var mode: Mode = Mode.SMOOTH
    var enabled: Boolean = false

    fun transitionLabel(seconds: Int): String = "AutoMix 0:${seconds.toString().padStart(2, '0')}"
}
