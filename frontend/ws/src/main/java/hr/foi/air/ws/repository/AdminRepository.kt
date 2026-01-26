package hr.foi.air.ws.repository

import hr.foi.air.ws.models.RegistrationBody
import hr.foi.air.ws.models.UserAdmin
import hr.foi.air.ws.network.AdminService
import hr.foi.air.ws.repository.interfaces.IAdminRepository

class AdminRepository(
    private val adminService: AdminService
) : IAdminRepository {

    override suspend fun getEmployees(): List<UserAdmin> {
        val response = adminService.getEmployees()
        return response.data.toList()
    }

    override suspend fun addEmployee(body: RegistrationBody) {
        adminService.createEmployee(body)
    }

    override suspend fun deleteEmployee(userId: Int) {
        adminService.deleteEmployee(userId)
    }
}
