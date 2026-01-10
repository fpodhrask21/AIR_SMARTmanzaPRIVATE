package hr.foi.air.login.domain.use_case

import javax.inject.Inject

class ValidatePasswordUseCase @Inject constructor() {
    operator fun invoke(password: String): ValidationResult {
        if (password.isBlank()) {
            return ValidationResult(successful = false, errorMessage = "Lozinka je obavezna")
        }
        if (password.length < 6) {
            return ValidationResult(successful = false, errorMessage = "Lozinka mora imati barem 6 znakova")
        }
        return ValidationResult(successful = true)
    }
}