package hr.foi.air.smartmenza.viewmodels

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import hr.foi.air.ws.network.NetworkService
import hr.foi.air.ws.models.RegistrationBody
import hr.foi.air.ws.models.UserAdmin
import hr.foi.air.ws.repository.AdminRepository
import kotlinx.coroutines.launch

class AdminUserViewModel : ViewModel() {
    private val repository = AdminRepository(NetworkService.adminService)
    val employees = MutableLiveData<List<UserAdmin>>()

    fun loadEmployees() {
        viewModelScope.launch {
            try {
                employees.value = repository.getEmployees()
            } catch (e: Exception) {
                Log.e("Backend", "Error: ${e.message}")
                employees.value = emptyList()
            }
        }
    }

    fun addEmployee(body: RegistrationBody) {
        viewModelScope.launch {
            try {
                repository.addEmployee(body)
                loadEmployees()
            } catch (e: Exception) {
                Log.e("Backend", "Error, unable to create employee: ${e.message}")
            }
        }
    }

    fun deleteEmployee(userId: Int) {
        viewModelScope.launch {
            try {
                repository.deleteEmployee(userId)
                loadEmployees()
            } catch (e: Exception) {
                Log.e("Backend", "Error, unable to delete employee: ${e.message}")
            }
        }
    }
}

