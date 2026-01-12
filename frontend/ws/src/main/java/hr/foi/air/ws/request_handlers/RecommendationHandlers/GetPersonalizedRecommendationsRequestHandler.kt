class GetPersonalizedRecommendationsRequestHandler(
    private val studentId: Int
) : TemplateRequestHandler<RecommendedMeal>() {

    override fun getServiceCall():
            Call<SuccessfulResponseBody<RecommendedMeal>> {

        return NetworkService.recommendationService
            .getPersonalizedRecommendations(studentId)
    }
}
