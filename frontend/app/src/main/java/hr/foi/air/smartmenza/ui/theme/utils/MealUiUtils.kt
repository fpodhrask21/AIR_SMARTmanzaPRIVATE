package hr.foi.air.smartmenza.ui.theme.utils

fun mealRank(category: String?): Int =
    when (category?.trim()?.lowercase()) {
        "juha" -> 0
        "glavno jelo" -> 1
        "prilog" -> 2
        "salata" -> 3
        "desert" -> 4
        else -> 99
    }

fun isMainDish(category: String?): Boolean =
    category?.trim()?.equals("Glavno jelo", ignoreCase = true) == true

