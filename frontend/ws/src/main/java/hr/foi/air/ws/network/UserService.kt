package hr.foi.air.ws.network

import com.google.gson.JsonElement
import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.models.UpdateUserBody
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.PUT
import retrofit2.http.Path

interface UserService {
    @PUT("UpdateUser/{userId}")
    fun updateProfile(
        @Path("userId") userId: Int,
        @Body userData: UpdateUserBody
    ): Call<SuccessfulResponseBody<JsonElement>>
}