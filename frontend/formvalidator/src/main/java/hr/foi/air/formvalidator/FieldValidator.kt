package hr.foi.air.formvalidator

class FieldValidator<T>(
    private val rules: MutableList<Validator<T>> = mutableListOf()
) {

    fun rule(validator: Validator<T>): FieldValidator<T> {
        rules += validator
        return this
    }

    fun validate(value: T): List<ValidationResult.Error> {
        return rules
            .mapNotNull { it.validate(value) as? ValidationResult.Error }
    }
}