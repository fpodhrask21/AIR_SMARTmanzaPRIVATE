package hr.foi.air.ws.repository.interfaces

import hr.foi.air.ws.models.RegistrationBody
import hr.foi.air.ws.models.UserAdmin

interface IAdminRepository {

    suspend fun getEmployees(): List<UserAdmin>

    suspend fun addEmployee(body: RegistrationBody)

    suspend fun deleteEmployee(userId: Int)

}