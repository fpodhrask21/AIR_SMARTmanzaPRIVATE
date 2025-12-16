import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.network.NetworkService
import hr.foi.air.ws.request_handlers.TemplateRequestHandler
import retrofit2.Call

class DeleteMenuRequestHandler(
    private val menuId: Int
) : TemplateRequestHandler<String>() {

    override fun getServiceCall(): Call<SuccessfulResponseBody<String>> {
        val service = NetworkService.menuService
        return service.deleteMenu(menuId)
    }
}
