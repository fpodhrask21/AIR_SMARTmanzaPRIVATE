package hr.foi.air.login.data

import hr.foi.air.login.domain.model.User

data class LoginResult(
    val token: String,
    val user: User
)
