package hr.foi.air.smartmenza.helpers

import android.util.Log
import hr.foi.air.core.network.RequestHandler
import hr.foi.air.core.network.ResponseListener
import hr.foi.air.core.network.models.ErrorResponseBody
import hr.foi.air.core.network.models.SuccessfulResponseBody

object RequestExecutor {
    fun <T> execute(
        handler: RequestHandler<T>,
        onSuccess: (List<T>) -> Unit = {},
        onError: (String) -> Unit = {},
        actionName: String = ""
    ) {
        handler.sendRequest(object : ResponseListener<T> {
            override fun onSuccessfulResponse(response: SuccessfulResponseBody<T>) {
                Log.d("Backend", "$actionName: Success")
                onSuccess(response.data?.toList() ?: emptyList())
            }

            override fun onErrorResponse(response: ErrorResponseBody) {
                Log.e("Backend", "$actionName error: ${response.message}")
                onError(response.message)
            }

            override fun onNetworkFailure(t: Throwable) {
                Log.e("Backend", "$actionName network failure: ${t.message}")
                onError(t.message ?: "Unknown error")
            }
        })
    }
}
