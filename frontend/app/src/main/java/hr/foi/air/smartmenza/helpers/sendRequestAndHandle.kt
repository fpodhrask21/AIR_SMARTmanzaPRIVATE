package hr.foi.air.smartmenza.helpers

import android.util.Log
import hr.foi.air.core.network.ResponseListener
import hr.foi.air.core.network.models.ErrorResponseBody
import hr.foi.air.core.network.models.SuccessfulResponseBody
import hr.foi.air.ws.request_handlers.UniversalRequestHandler

private fun <T> sendRequestAndHandle(
    handler: UniversalRequestHandler<T>,
    onSuccess: (List<T>) -> Unit
) {
    handler.sendRequest(object : ResponseListener<T> {
        override fun onSuccessfulResponse(response: SuccessfulResponseBody<T>) {
            onSuccess(response.data.toList())
        }

        override fun onErrorResponse(response: ErrorResponseBody) {
            Log.e("Backend", "Backend error: ${response.message}")
            onSuccess(emptyList())
        }

        override fun onNetworkFailure(t: Throwable) {
            Log.e("Backend", "Network failure: ${t.message}")
        }
    })
}
