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
import androidx.compose.foundation.text.KeyboardOptions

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
    var sex by remember { mutableStateOf("") }
    var activityLevel by remember { mutableStateOf(2) }

    LaunchedEffect(Unit) { vm.load(userId) }

    LaunchedEffect(existing) {
        existing?.let {
            height = it.height.toString()
            weight = it.weight.toString()
            age = it.age.toString()
            goal = it.weightGoal.toString()
            sex = it.sex
            activityLevel = it.activityLevel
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
                .padding(horizontal = 16.dp, vertical = 8.dp) // Smanjen vertikalni padding
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp) // Smanjen razmak (sa 12 na 8)
        ) {
            if (error != null) {
                Text(text = error!!, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
            }

            // RED 1: Visina i Težina
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = height,
                    onValueChange = { height = it },
                    label = { Text("Visina (cm)") },
                    modifier = Modifier.weight(1f),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
                )
                OutlinedTextField(
                    value = weight,
                    onValueChange = { weight = it },
                    label = { Text("Težina (kg)") },
                    modifier = Modifier.weight(1f),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
                )
            }

            // RED 2: Dob i Ciljana težina
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = age,
                    onValueChange = { age = it },
                    label = { Text("Dob") },
                    modifier = Modifier.weight(1f),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                )
                OutlinedTextField(
                    value = goal,
                    onValueChange = { goal = it },
                    label = { Text("Ciljana težina") },
                    modifier = Modifier.weight(1f),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
                )
            }

            // SPOL - u jednom redu
            Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                Text("Spol: ", modifier = Modifier.padding(end = 8.dp))
                listOf("Male" to "Muško", "Female" to "Žensko").forEach { (value, label) ->
                    RadioButton(selected = sex == value, onClick = { sex = value })
                    Text(label, modifier = Modifier.padding(end = 12.dp))
                }
            }

            Text("Učestalost vježbanja:")

            // AKTIVNOST - 2x2 Mreža (štedi jako puno prostora)
            val activities = listOf(
                2 to "1x tjedno",
                3 to "2–3x tjedno",
                4 to "5x tjedno",
                5 to "Svaki dan"
            )

            Column {
                activities.chunked(2).forEach { rowItems ->
                    Row(modifier = Modifier.fillMaxWidth()) {
                        rowItems.forEach { (value, label) ->
                            Row(
                                modifier = Modifier.weight(1f),
                                verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
                            ) {
                                RadioButton(selected = activityLevel == value, onClick = { activityLevel = value })
                                Text(label, style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f)) // Gura gumb na dno ako ostane mjesta

            Button(
                onClick = {
                    val body = UserDataUpsertBody(
                        height = height.replace(",", ".").toDoubleOrNull() ?: 0.0,
                        weight = weight.replace(",", ".").toDoubleOrNull() ?: 0.0,
                        age = age.toIntOrNull() ?: 0,
                        weightGoal = goal.replace(",", ".").toDoubleOrNull() ?: 0.0,
                        sex = sex,
                        activityLevel = activityLevel
                    )
                    vm.save(userId, body)
                },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                enabled = !isLoading
            ) {
                if (isLoading) CircularProgressIndicator(modifier = Modifier.size(24.dp))
                else Text("Spremi")
            }
        }
    }
}