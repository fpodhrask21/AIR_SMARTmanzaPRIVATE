package hr.foi.air.login.data.remote

import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApi {

    @POST("/api/Auth/login")
    suspend fun login(@Body request: LoginRequest): LoginResponse


}