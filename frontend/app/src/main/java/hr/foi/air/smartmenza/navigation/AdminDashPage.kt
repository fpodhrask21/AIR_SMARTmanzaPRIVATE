package hr.foi.air.smartmenza.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import hr.foi.air.smartmenza.viewmodels.AdminUserViewModel
import hr.foi.air.smartmenza.viewmodels.ReviewReportViewModel
import hr.foi.air.ws.models.RegistrationBody

@Composable
fun AdminDashPage(
    reportViewModel: ReviewReportViewModel = viewModel(),
    userViewModel: AdminUserViewModel = viewModel()
) {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Prijave", "Zaposlenici")

    Column(modifier = Modifier.fillMaxSize()) {

        // HEADER
        Text(
            text = "Admin Dashboard",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(16.dp)
        )

        TabRow(selectedTabIndex = selectedTab) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = { Text(title) }
                )
            }
        }

        when (selectedTab) {
            0 -> ReportsSection(reportViewModel)
            1 -> EmployeesSection(userViewModel)
        }
    }
}

@Composable
fun ReportsSection(viewModel: ReviewReportViewModel) {
    val reports by viewModel.reports.observeAsState(emptyList())

    LaunchedEffect(Unit) {
        viewModel.getPendingReports()
    }

    LazyColumn(modifier = Modifier.padding(16.dp)) {

        if (reports.isEmpty()) {
            item {
                Text("Nema novih prijava", color = Color.Gray)
            }
        }

        items(reports) { report ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(Modifier.padding(16.dp)) {

                    Text(
                        text = "Prijavitelj: ${report.reporterName}",
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = "Recenzija: ${report.comment}",
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = "Razlog: ${report.reason}",
                        fontWeight = FontWeight.SemiBold
                    )

                    Spacer(Modifier.height(8.dp))

                    Row(
                        horizontalArrangement = Arrangement.End,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        TextButton(onClick = {
                            viewModel.rejectReport(report.id!!)
                        }) {
                            Text("Odbij")
                        }

                        Button(onClick = {
                            viewModel.resolveReport(report.id!!)
                        }) {
                            Text("Prihvati")
                        }
                    }
                }
            }

            Spacer(Modifier.height(12.dp))
        }
    }
}

@Composable
fun EmployeesSection(viewModel: AdminUserViewModel) {
    val employees by viewModel.employees.observeAsState(emptyList())
    var showAddDialog by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        viewModel.loadEmployees()
    }

    Column(Modifier.padding(16.dp)) {

        Button(onClick = { showAddDialog = true }) {
            Text("Dodaj zaposlenika")
        }

        Spacer(Modifier.height(16.dp))

        employees.forEach { user ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            ) {
                Row(
                    Modifier.padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text("${user.firstName} ${user.lastName}")
                        Text(user.email, color = Color.Gray)
                    }

                    IconButton(onClick = {
                        viewModel.deleteEmployee(user.id!!)
                    }) {
                        Icon(Icons.Default.Delete, contentDescription = null)
                    }
                }
            }

            Spacer(Modifier.height(8.dp))
        }
    }

    if (showAddDialog) {
        AddEmployeeDialog(
            onDismiss = { showAddDialog = false },
            onConfirm = {
                viewModel.addEmployee(it)
                showAddDialog = false
            }
        )
    }
}

@Composable
fun AddEmployeeDialog(
    onDismiss: () -> Unit,
    onConfirm: (RegistrationBody) -> Unit
) {
    var first by remember { mutableStateOf("") }
    var last by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Novi zaposlenik") },
        confirmButton = {
            Button(onClick = {
                onConfirm(RegistrationBody(first, last, email, pass))
            }) { Text("Spremi") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Odustani") }
        },
        text = {
            Column {
                OutlinedTextField(first, { first = it }, label = { Text("Ime") })
                OutlinedTextField(last, { last = it }, label = { Text("Prezime") })
                OutlinedTextField(email, { email = it }, label = { Text("Email (example@menza.hr)") })
                OutlinedTextField(pass, { pass = it }, label = { Text("Lozinka") })
            }
        }
    )
}





