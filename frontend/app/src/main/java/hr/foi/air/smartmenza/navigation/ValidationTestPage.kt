package hr.foi.air.smartmenza.navigation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import hr.foi.air.formvalidator.FieldValidator
import hr.foi.air.formvalidator.Validators

@Composable
fun ValidationTestPage(
    modifier: Modifier = Modifier
) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    var usernameErrors by remember { mutableStateOf<List<String>>(emptyList()) }
    var passwordErrors by remember { mutableStateOf<List<String>>(emptyList()) }

    val usernameValidator = remember {
        FieldValidator<String>()
            .rule(Validators.notBlank("Username ne smije biti prazan"))
            .rule(Validators.minLength(3, "Minimalna duljina korisničkog imena je 3"))
    }

    val passwordValidator = remember {
        FieldValidator<String>()
            .rule(Validators.notBlank("Password ne smije biti prazan"))
            .rule(Validators.minLength(6, "Minimalna duljina lozinke je 6"))
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {

        Text("Test validacije (JAR Framework)", style = MaterialTheme.typography.headlineSmall)

        OutlinedTextField(
            value = username,
            onValueChange = {
                username = it
            },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Username") }
        )

        usernameErrors.forEach { err ->
            Text(text = err, color = Color.Red, fontSize = 14.sp)
        }

        OutlinedTextField(
            value = password,
            onValueChange = {
                password = it
            },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Password") }
        )

        passwordErrors.forEach { err ->
            Text(text = err, color = Color.Red, fontSize = 14.sp)
        }

        Button(
            onClick = {
                // Validacija pomoću JAR frameworka
                usernameErrors =
                    usernameValidator.validate(username).map { it.message }

                passwordErrors =
                    passwordValidator.validate(password).map { it.message }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Submit")
        }
    }

}
