package hr.foi.air.login.presentation

data class LoginState(
    val email: String = "ivan@student.hr",
    val emailError: String? = null,
    val password: String = "123456",
    val passwordError: String? = null,
    val isLoading: Boolean = false,
    val generalError: String? = null,
    val isSuccess: Boolean = false
)
