package hr.foi.air.login.core

sealed class AuthError {
    //LOGIN
    object InvalidCredentials : AuthError()

    //REGISTRACIJA
    object EmailAlreadyExists : AuthError()
    object WeakPassword : AuthError()

    //TEHNIČKE GREŠKE
    object NetworkError : AuthError()
    object ServerError : AuthError()
    object UnknownError : AuthError()
}


