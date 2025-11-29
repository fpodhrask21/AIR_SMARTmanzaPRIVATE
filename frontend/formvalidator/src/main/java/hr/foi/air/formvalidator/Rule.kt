package hr.foi.air.formvalidator

class Rule<T>(
    private val message: String,
    private val predicate: (T) -> Boolean
) : Validator<T> {

    override fun validate(value: T): ValidationResult {
        return if (predicate(value)) {
            ValidationResult.Success
        } else {
            ValidationResult.Error(message)
        }
    }
}