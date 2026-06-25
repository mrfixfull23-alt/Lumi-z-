package com.lumiz.editor.util

object TimelineUtils {
    /**
     * Format milliseconds to HH:MM:SS.ms format
     */
    fun formatTime(timeMs: Long): String {
        val totalSeconds = timeMs / 1000
        val hours = totalSeconds / 3600
        val minutes = (totalSeconds % 3600) / 60
        val seconds = totalSeconds % 60
        val milliseconds = timeMs % 1000

        return String.format("%02d:%02d:%02d.%02d", hours, minutes, seconds, milliseconds / 10)
    }

    /**
     * Format milliseconds to MM:SS format
     */
    fun formatTimeShort(timeMs: Long): String {
        val totalSeconds = timeMs / 1000
        val minutes = totalSeconds / 60
        val seconds = totalSeconds % 60

        return String.format("%02d:%02d", minutes, seconds)
    }

    /**
     * Parse HH:MM:SS format to milliseconds
     */
    fun parseTimeString(time: String): Long {
        val parts = time.split(":").map { it.toIntOrNull() ?: 0 }
        return when (parts.size) {
            3 -> ((parts[0] * 3600L) + (parts[1] * 60L) + parts[2]) * 1000
            2 -> ((parts[0] * 60L) + parts[1]) * 1000
            else -> 0L
        }
    }

    /**
     * Check if two timeline items overlap
     */
    fun checkOverlap(
        startA: Long,
        endA: Long,
        startB: Long,
        endB: Long
    ): Boolean {
        return startA < endB && startB < endA
    }

    /**
     * Calculate timeline item end time
     */
    fun getEndTime(startTimeMs: Long, durationMs: Long): Long {
        return startTimeMs + durationMs
    }

    /**
     * Snap time to nearest frame
     */
    fun snapToFrame(timeMs: Long, fps: Int): Long {
        val frameMs = 1000L / fps
        return (timeMs / frameMs) * frameMs
    }
}
