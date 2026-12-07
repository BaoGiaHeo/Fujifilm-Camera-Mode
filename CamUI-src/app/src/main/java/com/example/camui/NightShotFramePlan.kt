package com.example.camui

/**
 * Night Shot frame targets: 3 s -> 48 frames, 5 s -> 70 frames, 10 s -> 100 frames.
 * The value is an upper bound. The capture loop stops at whichever comes first:
 * the target count or the duration deadline, so slower sensors simply collect
 * as many frames as they can inside the chosen window.
 */
internal object NightShotFramePlan {
    const val MIN_SECONDS = 3
    const val MAX_SECONDS = 10
    const val MIN_FRAMES = 48
    const val MAX_FRAMES = 100

    fun targetFrames(durationSeconds: Int): Int {
        val seconds = durationSeconds.coerceIn(MIN_SECONDS, MAX_SECONDS)
        return when {
            seconds <= 3 -> 48
            seconds <= 5 -> 48 + (seconds - 3) * 11   // 3 s = 48, 5 s = 70
            else -> 70 + ((seconds - 5) * 30) / 5     // 5 s = 70, 10 s = 100
        }.coerceIn(MIN_FRAMES, MAX_FRAMES)
    }
}
