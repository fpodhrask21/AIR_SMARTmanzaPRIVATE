package hr.foi.air.login.presentation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun LoginPage(
    viewModel: LoginViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit
) {
    val state by viewModel.state.collectAsState()
    val context = LocalContext.current

    var passwordVisible by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.CenterStart) {
            IconButton(onClick = onNavigateBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Natrag")
            }
        }

        Text(
            text = "Pozdrav, dobrodošao!",
            fontSize = 24.sp,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(48.dp))

        OutlinedTextField(
            value = state.email,
            onValueChange = { viewModel.onEmailChange(it) },
            label = { Text("E-mail Adresa") },
            isError = state.emailError != null,
            supportingText = {
                state.emailError?.let { errorMsg ->
                    Text(errorMsg, color = MaterialTheme.colorScheme.error)
                }
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = state.password,
            onValueChange = { viewModel.onPasswordChange(it) },
            label = { Text("Lozinka") },
            isError = state.passwordError != null,
            supportingText = {
                state.passwordError?.let { errorMsg ->
                    Text(errorMsg, color = MaterialTheme.colorScheme.error)
                }
            },
            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            trailingIcon = {
                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                    Icon(
                        imageVector = if (passwordVisible) Icons.Filled.Visibility else Icons.Filled.VisibilityOff,
                        contentDescription = "Toggle password"
                    )
                }
            },
            modifier = Modifier.fillMaxWidth()
        )

        state.generalError?.let { error ->
            Spacer(modifier = Modifier.height(16.dp))
            Surface(
                color = MaterialTheme.colorScheme.errorContainer,
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = error,
                    color = MaterialTheme.colorScheme.onErrorContainer,
                    modifier = Modifier.padding(12.dp)
                )
            }
        }

        /*Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = rememberMe, onCheckedChange = { rememberMe = it })
                Text("Zapamti me")
            }
            TextButton(onClick = { /* TODO forgot password */ }) {
                Text("Zaboravljena lozinka?", color = Color.Black)
            }
        } */

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = { viewModel.login() },
            enabled = !state.isLoading,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Black,
                contentColor = Color.White
            )
        ) {
            if (state.isLoading) {
                CircularProgressIndicator(color = Color.White)
            } else {
                Text("Prijavi se", fontSize = 16.sp)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedButton(
            onClick = {
                viewModel.initiateGoogleLogin(context)
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = Color.Black
            )
        ) {
            //TODO:DODATI IKONU
            // Icon(painter = painterResource(id = R.drawable.ic_google), contentDescription = null)
            // Spacer(modifier = Modifier.width(8.dp))
            Text("Prijavi se s Google računom", fontSize = 16.sp)
        }

        Spacer(modifier = Modifier.height(16.dp))
        Text("DEV  - Kliknite text za auto-fill podataka", fontSize = 16.sp)

        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Admin: admin@menza.hr | 123456",
            fontSize = 16.sp,
            modifier = Modifier.clickable {
                viewModel.prefillCredentials(
                    email = "admin@menza.hr",
                    password = "123456"
                )
            }
        )

        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Zaposlenik: ivo@menza.hr | 123456",
            fontSize = 16.sp,
            modifier = Modifier.clickable {
                viewModel.prefillCredentials(
                    email = "ivo@menza.hr",
                    password = "123456"
                )
            }
        )

        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Student: ivan@student.hr | 123456",
            fontSize = 16.sp,
            modifier = Modifier.clickable {
                viewModel.prefillCredentials(
                    email = "ivan@student.hr",
                    password = "123456"
                )
            }
        )

        Spacer(modifier = Modifier.weight(1f))
    }
}

@Composable
fun DevLoginHint(
    label: String,
    email: String,
    password: String,
    onClick: (String, String) -> Unit
) {
    Text(
        text = "$label: $email | $password",
        fontSize = 16.sp,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.clickable {
            onClick(email, password)
        }
    )
}
