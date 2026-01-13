class RecommendationsViewModel : ViewModel() {

    private val _meals = MutableLiveData<List<RecommendedMeal>>()
    val meals: LiveData<List<RecommendedMeal>> = _meals

    fun loadRecommendations(request: RecommendationRequest) {
        GetRecommendationsRequestHandler(request)
            .sendRequest(object : ResponseListener<RecommendedMeal> {

                override fun onSuccessfulResponse(
                    response: SuccessfulResponseBody<RecommendedMeal>
                ) {
                    _meals.postValue(response.data)
                }

                override fun onErrorResponse(response: ErrorResponseBody) {}
                override fun onNetworkFailure(t: Throwable) {}
            })
    }
}
