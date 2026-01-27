package hr.foi.air.login.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.gson.JsonElement
import dagger.hilt.android.lifecycle.HiltViewModel
import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.login.data.AuthRepository
import hr.foi.air.login.domain.model.User
import hr.foi.air.ws.models.UpdateUserBody
import hr.foi.air.ws.network.NetworkService
import hr.foi.air.ws.network.UserService
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(private val repo: AuthRepository) : ViewModel() {

    val currentUser: StateFlow<User?> = repo.currentUser
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = null
        )

    fun logout() {
        viewModelScope.launch {
            repo.logout()
        }
    }
    fun updateProfile(name: String, surname: String, email: String, pass: String) {
        val userId = 1
        val updateData = UpdateUserBody(name, surname, email, if (pass.isEmpty()) null else pass)

        // Poziv servisa
        NetworkService.userService.updateProfile(userId, updateData).enqueue(object :
            Callback<SuccessfulResponseBody<JsonElement>> {
            override fun onResponse(call: Call<SuccessfulResponseBody<JsonElement>>, response: Response<SuccessfulResponseBody<JsonElement>>) {
                if (response.isSuccessful) {
                    Log.d("PROFILE", "Uspješno ažurirano!")
                    // Ovdje možeš dodati navigaciju nazad ili Toast poruku
                }
            }

            override fun onFailure(call: Call<SuccessfulResponseBody<JsonElement>>, t: Throwable) {
                Log.e("PROFILE", "Greška: ${t.message}")
            }
        })
    }
}