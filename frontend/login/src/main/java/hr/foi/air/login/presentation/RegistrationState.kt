package hr.foi.air.login.presentation

data class RegistrationState(
    val firstName: String = "",
    val firstNameError: String? = null,
    val lastName: String = "",
    val lastNameError: String? = null,
    val email: String = "",
    val emailError: String? = null,
    val password: String = "",
    val passwordError: String? = null,
    val confirmPassword: String = "",
    val confirmPasswordError: String? = null,
    val role: String = "Student",
    val isLoading: Boolean = false,
    val generalError: String? = null
)