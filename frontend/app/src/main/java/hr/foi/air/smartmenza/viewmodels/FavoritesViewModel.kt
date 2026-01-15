package hr.foi.air.smartmenza.viewmodels


import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import hr.foi.air.core.network.ResponseListener
import hr.foi.air.core.network.models.ErrorResponseBody
import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.models.Meal
import hr.foi.air.ws.network.NetworkService
import hr.foi.air.ws.request_handlers.favorites_handlers.GetFavoritesRequestHandler
import retrofit2.Call
import retrofit2.Response
class FavoritesViewModel : ViewModel() {
    val favorites = MutableLiveData<List<Meal>>(emptyList())
    val isLoading = MutableLiveData(false)

    init {
        android.util.Log.d("VIEWMODEL_TEST", "ViewModel je inicijaliziran!")
    }

    fun loadFavorites(userId: Int) {
        isLoading.value = true

        NetworkService.favoriteService.getFavorites(userId).enqueue(object : retrofit2.Callback<SuccessfulResponseBody<com.google.gson.JsonElement>> {
            override fun onResponse(
                call: Call<SuccessfulResponseBody<com.google.gson.JsonElement>>,
                response: Response<SuccessfulResponseBody<com.google.gson.JsonElement>>
            ) {
                isLoading.postValue(false)
                if (response.isSuccessful && response.body() != null) {
                    try {
                        val body = response.body()
                        if (body != null) {
                            val gson = com.google.gson.Gson()

                            val rawData = body.data as Array<*>

                            val mealList = mutableListOf<Meal>()

                            for (element in rawData) {
                                val jsonElement = element as com.google.gson.JsonElement
                                val singleMeal = gson.fromJson(jsonElement, Meal::class.java)
                                mealList.add(singleMeal)
                            }
                            android.util.Log.d("VIEWMODEL_TEST", "USPJEH: Ručno mapirano ${mealList.size} jela")
                            favorites.postValue(mealList)
                        }
                    } catch (e: Exception) {
                        android.util.Log.e("VIEWMODEL_TEST", "Greška pri mapiranju: ${e.message}")
                    }
                }
            }

            override fun onFailure(call: Call<SuccessfulResponseBody<com.google.gson.JsonElement>>, t: Throwable) {
                isLoading.postValue(false)
                android.util.Log.e("VIEWMODEL_TEST", "MREŽNA GREŠKA: ${t.message}")
            }
        })
    }


    fun removeFavorite(userId: Int, mealId: Int) {
        NetworkService.favoriteService.deleteFavorite(userId, mealId).enqueue(object : retrofit2.Callback<Unit> {
            override fun onResponse(call: retrofit2.Call<Unit>, response: retrofit2.Response<Unit>) {
                if (response.isSuccessful) {
                    val updatedList = favorites.value?.filter { it.id != mealId }
                    favorites.postValue(updatedList ?: emptyList())
                    android.util.Log.d("VIEWMODEL", "Uspješno obrisano jelo: $mealId")
                }
            }

            override fun onFailure(call: retrofit2.Call<Unit>, t: Throwable) {
                android.util.Log.e("VIEWMODEL", "Greška pri brisanju: ${t.message}")
            }
        })
    }
}