package hr.foi.air.smartmenza.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import hr.foi.air.smartmenza.viewmodels.UserDataViewModel
import hr.foi.air.ws.models.UserDataUpsertBody

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserDataPage(
    userId: Int,
    onBack: () -> Unit,
    vm: UserDataViewModel = viewModel()
) {
    val isLoading by vm.isLoading.observeAsState(false)
    val error by vm.errorMessage.observeAsState(null)
    val existing by vm.data.observeAsState(null)

    var height by remember { mutableStateOf("") }
    var weight by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }
    var goal by remember { mutableStateOf("") }

    LaunchedEffect(Unit) { vm.load(userId) }

    LaunchedEffect(existing) {
        existing?.let {
            height = it.height.toString()
            weight = it.weight.toString()
            age = it.age.toString()
            goal = it.weightGoal.toString()
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Moji podaci") },
                navigationIcon = {
                    TextButton(onClick = onBack) { Text("Nazad") }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (error != null) {
                Text(text = error!!, color = MaterialTheme.colorScheme.error)
            }

            OutlinedTextField(
                value = height,
                onValueChange = { height = it },
                label = { Text("Visina (cm)") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = weight,
                onValueChange = { weight = it },
                label = { Text("Težina (kg)") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = age,
                onValueChange = { age = it },
                label = { Text("Dob") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = goal,
                onValueChange = { goal = it },
                label = { Text("Ciljana težina (kg)") },
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {
                    val body = UserDataUpsertBody(
                        height = height.replace(",", ".").toDoubleOrNull() ?: 0.0,
                        weight = weight.replace(",", ".").toDoubleOrNull() ?: 0.0,
                        age = age.toIntOrNull() ?: 0,
                        weightGoal = goal.replace(",", ".").toDoubleOrNull() ?: 0.0
                    )
                    vm.save(userId, body)
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = !isLoading
            ) {
                if (isLoading) CircularProgressIndicator(modifier = Modifier.size(18.dp))
                else Text("Spremi")
            }
        }
    }
}
