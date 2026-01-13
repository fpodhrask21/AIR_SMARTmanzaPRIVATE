using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Business.Models.Statistics
{
    public class StatisticsExportDto
    {
        public DateTime From { get; set; }
        public DateTime To { get; set; }

        public int TotalReviews { get; set; }

        public List<MostReviewedMealsStatisticsDto> MostReviewedMeals { get; set; }
        public List<RatedMealDto> TopRatedMeals { get; set; }
        public List<RatedMealDto> LowestRatedMeals { get; set; }
    }

}
