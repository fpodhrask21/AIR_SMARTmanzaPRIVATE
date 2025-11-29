package hr.foi.air.formvalidator

object Validators {

    fun notBlank(message: String = "Field must not be blank"): Rule<String> =
        Rule(message) { it.isNotBlank() }

    fun minLength(min: Int, message: String = "Minimum length is $min"): Rule<String> =
        Rule(message) { it.length >= min }

    fun maxLength(max: Int, message: String = "Maximum length is $max"): Rule<String> =
        Rule(message) { it.length <= max }

    fun <T : Number> minValue(min: T, message: String = "Minimum value is $min"): Rule<T> =
        Rule(message) { it.toDouble() >= min.toDouble() }

    fun <T : Number> maxValue(max: T, message: String = "Maximum value is $max"): Rule<T> =
        Rule(message) { it.toDouble() <= max.toDouble() }
}