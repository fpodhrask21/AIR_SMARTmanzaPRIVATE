using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Business.Models.Statistics
{
    public class MostReviewedMealsStatisticsDto
    {
        public int MealId { get; set; }
        public string MealName { get; set; } = string.Empty;

        public int ReviewsCount { get; set; }
        public double AverageRating { get; set; }
    }
}
