package hr.foi.air.smartmenza.ws.models

enum class ActivityLevel(val id: Int, val label: String) {
    REARLY(0, "Nedovoljno aktivnosti"),
    ONE_PER_WEEK(1, "1x tjedno"),
    TWO_TO_THREE(2, "2–3x tjedno"),
    FIVE_PER_WEEK(3, "5x tjedno"),
    EVERY_DAY(4, "Svaki dan")
}
