using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Business.Models.Statistics
{
    public class ProblematicMealDto
    {
        public int MealId { get; set; }
        public string MealName { get; set; } = string.Empty;

        public double AverageRating { get; set; }
        public int ReviewsCount { get; set; }

        public bool IsProblematic => ReviewsCount >= 10 && AverageRating < 3.0;
    }
}
