package hr.foi.air.ws.request_handlers

import hr.foi.air.core.network.models.SuccessfulResponseBody
import retrofit2.Call

class UniversalRequestHandler<T> (
    private val callProvider: () -> Call<SuccessfulResponseBody<T>>
) : TemplateRequestHandler<T>() {
    override fun getServiceCall(): Call<SuccessfulResponseBody<T>> {
        return callProvider()
    }
}