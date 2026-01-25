package hr.foi.air.smartmenza.viewmodels

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import hr.foi.air.login.data.storage.CryptoManager
import hr.foi.air.login.data.storage.UserPreferencesRepository
import hr.foi.air.smartmenza.App
import hr.foi.air.ws.models.RecommendedMealDto
import hr.foi.air.ws.network.NetworkService
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class HomeViewModel : ViewModel() {

    val topRecommendation = MutableLiveData<RecommendedMealDto?>(null)
    val isLoading = MutableLiveData(false)
    val errorMessage = MutableLiveData<String?>(null)

    private val appContext = App.context
    private val userPrefs = UserPreferencesRepository(appContext, CryptoManager(appContext))

    fun loadTopRecommendation(date: String? = null, mealType: String? = null) {
        isLoading.value = true
        errorMessage.value = null

        viewModelScope.launch {
            val studentId = userPrefs.userFlow.first()?.id
            if (studentId == null) {
                isLoading.postValue(false)
                errorMessage.postValue("Nije pronađen studentId. Prijavi se ponovno.")
                return@launch
            }

            NetworkService.recommendationService
                .getPersonalizedRecommendations(studentId, date, mealType)
                .enqueue(object : Callback<List<RecommendedMealDto>> {
                    override fun onResponse(
                        call: Call<List<RecommendedMealDto>>,
                        response: Response<List<RecommendedMealDto>>
                    ) {
                        isLoading.postValue(false)
                        if (response.isSuccessful) {
                            topRecommendation.postValue(response.body()?.firstOrNull())
                        } else {
                            errorMessage.postValue("Greška (${response.code()}) pri dohvaćanju preporuke.")
                        }
                    }

                    override fun onFailure(call: Call<List<RecommendedMealDto>>, t: Throwable) {
                        isLoading.postValue(false)
                        errorMessage.postValue("Provjeri internet i pokušaj ponovno.")
                    }
                })
        }
    }
}
