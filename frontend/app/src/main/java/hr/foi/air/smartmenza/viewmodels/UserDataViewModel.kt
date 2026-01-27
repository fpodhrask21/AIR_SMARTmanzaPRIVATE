package hr.foi.air.smartmenza.viewmodels

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import hr.foi.air.ws.models.UserDataDto
import hr.foi.air.ws.models.UserDataUpsertBody
import hr.foi.air.ws.network.NetworkService
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class UserDataViewModel : ViewModel() {

    val isLoading = MutableLiveData(false)
    val errorMessage = MutableLiveData<String?>(null)
    val data = MutableLiveData<UserDataDto?>(null)

    fun load(userId: Int) {
        isLoading.postValue(true)
        errorMessage.postValue(null)

        NetworkService.userDataService.getUserData(userId).enqueue(object : Callback<hr.foi.air.core.network.models.SuccessfulResponseBody<UserDataDto>> {
            override fun onResponse(
                call: Call<hr.foi.air.core.network.models.SuccessfulResponseBody<UserDataDto>>,
                response: Response<hr.foi.air.core.network.models.SuccessfulResponseBody<UserDataDto>>
            ) {
                isLoading.postValue(false)
                if (response.isSuccessful) {
                    data.postValue(response.body()?.data?.firstOrNull())
                } else if (response.code() == 404) {
                    data.postValue(null) // još nema unosa, nije problem
                } else {
                    errorMessage.postValue("Greška: ${response.code()}")
                }
            }

            override fun onFailure(call: Call<hr.foi.air.core.network.models.SuccessfulResponseBody<UserDataDto>>, t: Throwable) {
                isLoading.postValue(false)
                errorMessage.postValue(t.message ?: "Network error")
                Log.e("UserDataVM", "load failed", t)
            }
        })
    }

    fun save(userId: Int, body: UserDataUpsertBody, onSaved: (() -> Unit)? = null) {
        isLoading.postValue(true)
        errorMessage.postValue(null)

        NetworkService.userDataService.upsertUserData(userId, body).enqueue(object : Callback<hr.foi.air.core.network.models.SuccessfulResponseBody<UserDataDto>> {
            override fun onResponse(
                call: Call<hr.foi.air.core.network.models.SuccessfulResponseBody<UserDataDto>>,
                response: Response<hr.foi.air.core.network.models.SuccessfulResponseBody<UserDataDto>>
            ) {
                isLoading.postValue(false)
                if (response.isSuccessful) {
                    data.postValue(response.body()?.data?.firstOrNull())
                    onSaved?.invoke()
                } else {
                    errorMessage.postValue("Greška pri spremanju (${response.code()}).")
                }
            }

            override fun onFailure(call: Call<hr.foi.air.core.network.models.SuccessfulResponseBody<UserDataDto>>, t: Throwable) {
                isLoading.postValue(false)
                errorMessage.postValue(t.message ?: "Network error")
                Log.e("UserDataVM", "save failed", t)
            }
        })
    }
}
