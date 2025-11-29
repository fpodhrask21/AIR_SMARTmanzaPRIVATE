package hr.foi.air.formvalidator

interface Validator<T> {
    fun validate(value: T): ValidationResult
}