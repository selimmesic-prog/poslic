package com.poslic.core.utils

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.regex.Pattern

/**
 * String extensions
 */

fun String.isValidEmail(): Boolean {
    val emailPattern = Pattern.compile(
        "[a-zA-Z0-9+._%\\-]{1,256}" +
                "@" +
                "[a-zA-Z0-9][a-zA-Z0-9\\-]{0,64}" +
                "(" +
                "\\." +
                "[a-zA-Z0-9][a-zA-Z0-9\\-]{0,25}" +
                ")+"
    )
    return emailPattern.matcher(this).matches()
}

/**
 * Validates BiH phone number format (+387...)
 */
fun String.isValidBiHPhoneNumber(): Boolean {
    val cleanedNumber = this.replace(" ", "").replace("-", "")
    // BiH phone numbers start with +387 followed by 8-9 digits
    val bihPattern = Pattern.compile("^\\+387[0-9]{8,9}$")
    return bihPattern.matcher(cleanedNumber).matches()
}

fun String.isValidPassword(): Boolean {
    return this.length >= 6
}

fun String.capitalizeWords(): String {
    return this.split(" ")
        .joinToString(" ") { word ->
            word.lowercase().replaceFirstChar { it.uppercase() }
        }
}

/**
 * Date extensions
 */

fun Long.toFormattedDate(pattern: String = "dd.MM.yyyy"): String {
    val sdf = SimpleDateFormat(pattern, Locale("bs", "BA"))
    return sdf.format(Date(this))
}

fun Long.toFormattedDateTime(pattern: String = "dd.MM.yyyy HH:mm"): String {
    val sdf = SimpleDateFormat(pattern, Locale("bs", "BA"))
    return sdf.format(Date(this))
}

fun Long.toRelativeTime(): String {
    val now = System.currentTimeMillis()
    val diff = now - this

    return when {
        diff < 60_000 -> "Upravo sada" // Less than 1 minute
        diff < 3600_000 -> "${diff / 60_000} min" // Less than 1 hour
        diff < 86400_000 -> "${diff / 3600_000}h" // Less than 24 hours
        diff < 604800_000 -> "${diff / 86400_000}d" // Less than 7 days
        else -> toFormattedDate()
    }
}

/**
 * Number extensions
 */

fun Float.formatRating(): String {
    return if (this == this.toLong().toFloat()) {
        this.toLong().toString()
    } else {
        String.format(Locale.US, "%.1f", this)
    }
}

fun Double.formatPrice(): String {
    return if (this == this.toLong().toDouble()) {
        "${this.toLong()} KM"
    } else {
        String.format(Locale("bs", "BA"), "%.2f KM", this)
    }
}

fun Int.formatPrice(): String = this.toDouble().formatPrice()

/**
 * Result extensions
 */

inline fun <T> Result<T>.onSuccessSuspend(crossinline action: suspend (T) -> Unit): Result<T> {
    if (isSuccess) {
        getOrNull()?.let {
            kotlinx.coroutines.runBlocking { action(it) }
        }
    }
    return this
}

inline fun <T> Result<T>.onFailureSuspend(crossinline action: suspend (Throwable) -> Unit): Result<T> {
    exceptionOrNull()?.let {
        kotlinx.coroutines.runBlocking { action(it) }
    }
    return this
}

/**
 * Bosnian character-aware search extensions.
 *
 * Maps Bosnian diacritic characters to their base equivalents:
 * - č, ć -> c
 * - š -> s
 * - ž -> z
 * - đ -> d
 * - dž -> dz
 *
 * This allows users to search without using special characters
 * and still find results containing Bosnian diacritics.
 */

private val bosnianCharMap = mapOf(
    'č' to 'c',
    'ć' to 'c',
    'š' to 's',
    'ž' to 'z',
    'đ' to 'd',
    'Č' to 'C',
    'Ć' to 'C',
    'Š' to 'S',
    'Ž' to 'Z',
    'Đ' to 'D'
)

/**
 * Normalizes a string by replacing Bosnian diacritic characters with base equivalents.
 * Handles both individual characters and the "dž" digraph.
 */
fun String.normalizeBosnian(): String {
    val result = StringBuilder()
    var i = 0
    while (i < this.length) {
        // Check for "dž" digraph
        if (i < this.length - 1) {
            val currentChar = this[i]
            val nextChar = this[i + 1]
            if ((currentChar == 'd' || currentChar == 'D') &&
                (nextChar == 'ž' || nextChar == 'Ž')
            ) {
                result.append(if (currentChar.isUpperCase()) "DZ" else "dz")
                i += 2
                continue
            }
        }
        val c = this[i]
        result.append(bosnianCharMap[c] ?: c)
        i++
    }
    return result.toString()
}

/**
 * Performs a Bosnian-aware case-insensitive search.
 * Users can type without diacritics and find results with special characters.
 *
 * Examples:
 * - "ciscenje" matches "čišćenje"
 * - "zena" matches "žena"
 * - "sljivovica" matches "šljivovica"
 * - "dzem" matches "džem"
 */
fun String.containsBosnian(query: String): Boolean {
    return this.normalizeBosnian().contains(query.normalizeBosnian(), ignoreCase = true)
}
