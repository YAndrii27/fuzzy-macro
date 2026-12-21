package com.yandrii27.fuzzymacro.domain.util

import android.content.Context
import com.yandrii27.fuzzymacro.R
import java.util.Locale

fun Locale.usesImperialSystem(): Boolean {
    return when (country.uppercase(Locale.ROOT)) {
        "US", "LR", "MM" -> true
        else -> false
    }
}

fun formatDistance(meters: Float, context: Context, locale: Locale = Locale.getDefault()): String {
    return if (locale.usesImperialSystem()) {
        val feet = meters * 3.28084f
        val miles = meters / 1609.344f
        if (miles >= 0.25f) {
            val roundedMiles = (miles * 10).toInt() / 10f
            val formattedValue = if (roundedMiles == roundedMiles.toInt().toFloat()) {
                roundedMiles.toInt().toString()
            } else {
                String.format(locale, "%.1f", miles)
            }
            context.getString(R.string.unit_miles, formattedValue)
        } else {
            val roundedFeet = ((feet + 25) / 50).toInt() * 50
            context.getString(R.string.unit_feet, roundedFeet)
        }
    } else {
        if (meters >= 1000f) {
            val km = meters / 1000f
            val formattedValue = if (km == km.toInt().toFloat()) {
                km.toInt().toString()
            } else {
                String.format(locale, "%.1f", km)
            }
            context.getString(R.string.unit_kilometers, formattedValue)
        } else {
            context.getString(R.string.unit_meters, meters.toInt())
        }
    }
}

fun getRadiusPresets(locale: Locale): List<Float> {
    return if (locale.usesImperialSystem()) {
        listOf(91.44f, 243.84f, 402.34f, 804.67f, 1609.34f)
    } else {
        listOf(100f, 250f, 500f, 1000f)
    }
}
