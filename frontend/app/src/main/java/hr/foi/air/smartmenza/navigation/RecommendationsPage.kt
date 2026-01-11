@Composable
fun RecommendationsPage(
    userId: Int,
    viewModel: RecommendationsViewModel = viewModel()
) {
    val context = LocalContext.current
    val meals by viewModel.meals.observeAsState(emptyList())

    LaunchedEffect(Unit) {
        viewModel.loadRecommendations(
            RecommendationRequest(
                userId = userId,
                goalCalories = 2200,
                goalProtein = 130,
                goalFat = 70
            )
        )
    }

    AndroidView(
        factory = {
            val recyclerView = RecyclerView(it)
            recyclerView.layoutManager = LinearLayoutManager(it)
            recyclerView.adapter = RecommendedMealsAdapter()
            recyclerView
        },
        update = { recyclerView ->
            (recyclerView.adapter as RecommendedMealsAdapter)
                .submitList(meals)
        }
    )
}
