package hr.foi.air.ws.network

import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.models.RegistrationBody
import hr.foi.air.ws.models.UserAdmin
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface AdminService {
    @GET("User/employees")
    suspend fun getEmployees(): SuccessfulResponseBody<UserAdmin>

    @POST("User")
    suspend fun createEmployee(@Body body: RegistrationBody): SuccessfulResponseBody<UserAdmin>

    @DELETE("User/{userId}")
    suspend fun deleteEmployee(@Path("userId") userId: Int): SuccessfulResponseBody<UserAdmin>
}