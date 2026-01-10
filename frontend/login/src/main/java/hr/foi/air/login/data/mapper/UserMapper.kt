package hr.foi.air.login.data.mapper

import hr.foi.air.login.data.remote.LoginResponse
import hr.foi.air.login.domain.model.User

fun LoginResponse.toUser(): User {
    return User(
        id = this.user?.id ?: 0,
        email = this.user?.email ?: "",
        firstName = this.user?.firstName ?: "",
        lastName = this.user?.lastName ?: "",
        role = this.user?.role ?: "Student"
    )
}