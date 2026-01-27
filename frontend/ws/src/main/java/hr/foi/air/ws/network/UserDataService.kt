package hr.foi.air.ws.network

import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.models.UserDataDto
import hr.foi.air.ws.models.UserDataUpsertBody
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface UserDataService {

    @GET("UserData/{userId}")
    fun getUserData(@Path("userId") userId: Int): Call<SuccessfulResponseBody<UserDataDto>>

    @POST("UserData/{userId}")
    fun upsertUserData(
        @Path("userId") userId: Int,
        @Body body: UserDataUpsertBody
    ): Call<SuccessfulResponseBody<UserDataDto>>
}
