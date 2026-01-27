package hr.foi.air.smartmenza.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import hr.foi.air.ws.models.IngredientAnalysisRequest
import hr.foi.air.ws.models.NutritionalValue
import hr.foi.air.ws.network.NetworkService
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

@Composable
fun MealCreatePage() {
    var ingredients by remember { mutableStateOf("") }
    var calories by remember { mutableStateOf("") }
    var protein by remember { mutableStateOf("") }
    var fat by remember { mutableStateOf("") }
    var loading by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<String?>(null) }

    fun analyze() {
        loading = true
        error = null

        NetworkService.nutritionalValueService
            .analyzeIngredients(IngredientAnalysisRequest(ingredients))
            .enqueue(object : Callback<NutritionalValue> {
                override fun onResponse(call: Call<NutritionalValue>, response: Response<NutritionalValue>) {
                    loading = false
                    if (response.isSuccessful) {
                        val body = response.body()
                        calories = (body?.calories ?: 0.0).toString()
                        protein = (body?.protein ?: 0.0).toString()
                        fat = (body?.fat ?: 0.0).toString()
                    } else {
                        error = "Greška (${response.code()})"
                    }
                }

                override fun onFailure(call: Call<NutritionalValue>, t: Throwable) {
                    loading = false
                    error = "Provjeri internet i pokušaj ponovno."
                }
            })
    }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Kreiraj jelo (demo)", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = ingredients,
            onValueChange = { ingredients = it },
            label = { Text("Sastojci / opis") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3
        )

        Spacer(Modifier.height(10.dp))

        Button(
            onClick = { analyze() },
            enabled = ingredients.isNotBlank() && !loading
        ) {
            Text(if (loading) "Analiziram..." else "Analiziraj sastojke")
        }

        if (!error.isNullOrBlank()) {
            Spacer(Modifier.height(10.dp))
            Text(error!!, color = MaterialTheme.colorScheme.error)
        }

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(value = calories, onValueChange = { calories = it }, label = { Text("Kalorije") }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(value = protein, onValueChange = { protein = it }, label = { Text("Protein") }, modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(value = fat, onValueChange = { fat = it }, label = { Text("Masti") }, modifier = Modifier.fillMaxWidth())
    }
}
