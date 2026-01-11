class RecommendedMealsAdapter :
    ListAdapter<RecommendedMeal, RecommendedMealsAdapter.ViewHolder>(Diff()) {

    class ViewHolder(val binding: ItemRecommendedMealBinding)
        : RecyclerView.ViewHolder(binding.root) {

        fun bind(meal: RecommendedMeal) {
            binding.mealName.text = meal.name
            binding.calories.text = "${meal.calories} kcal"
            binding.protein.text = "${meal.protein} g proteina"
            binding.match.text = "${meal.goalMatchPercentage}%"
        }
    }
}
