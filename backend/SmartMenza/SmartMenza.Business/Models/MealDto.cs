using SmartMenza.Business.Models.Review;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Business.Models
{
    public class MealDto
    {
        public int Id { get; set; }
        public string Name { get; set; } = string.Empty;
        public string Description { get; set; } = string.Empty;
        public string ImageUrl { get; set; } = string.Empty;
        public string Category { get; set; } = string.Empty;
        public NutritionalValueDto? NutritionalValue { get; set; }
        public double AverageRating { get; set; }
        public bool IsFavorite { get; set; }
        public int ReviewsCount { get; set; }
        public ReviewResponseDto? MyReview { get; set; }
    }
}
