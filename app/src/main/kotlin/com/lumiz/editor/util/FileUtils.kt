package com.lumiz.editor.util

import android.content.Context
import android.net.Uri
import java.io.File

object FileUtils {
    fun getProjectsDirectory(context: Context): File {
        return File(context.filesDir, "projects").apply { mkdirs() }
    }

    fun getThumbnailsDirectory(context: Context): File {
        return File(context.cacheDir, "thumbnails").apply { mkdirs() }
    }

    fun getExportDirectory(context: Context): File {
        return File(context.filesDir, "exports").apply { mkdirs() }
    }

    fun getTemporaryDirectory(context: Context): File {
        return File(context.cacheDir, "temp").apply { mkdirs() }
    }

    fun getFileSizeInMB(file: File): Double {
        return file.length() / (1024.0 * 1024.0)
    }

    fun deleteRecursively(file: File): Boolean {
        return if (file.isDirectory) {
            file.listFiles()?.all { deleteRecursively(it) } == true && file.delete()
        } else {
            file.delete()
        }
    }

    fun getFileExtension(fileName: String): String {
        return fileName.substringAfterLast(".", "")
    }

    fun isVideoFile(fileName: String): Boolean {
        val videoExtensions = setOf("mp4", "mkv", "webm", "mov", "avi", "flv", "3gp")
        return getFileExtension(fileName).lowercase() in videoExtensions
    }

    fun isAudioFile(fileName: String): Boolean {
        val audioExtensions = setOf("mp3", "aac", "m4a", "wav", "flac", "ogg", "wma")
        return getFileExtension(fileName).lowercase() in audioExtensions
    }

    fun isImageFile(fileName: String): Boolean {
        val imageExtensions = setOf("jpg", "jpeg", "png", "gif", "bmp", "webp", "svg")
        return getFileExtension(fileName).lowercase() in imageExtensions
    }
}
