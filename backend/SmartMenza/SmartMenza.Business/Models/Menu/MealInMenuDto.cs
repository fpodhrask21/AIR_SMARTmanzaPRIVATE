using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Business.Models.Menu
{
    public class MealInMenuDto
    {
        public int Id { get; set; }

        public string Name { get; set; } = string.Empty;
        public string ImageUrl { get; set; } = string.Empty;
        public string Category { get; set; } = string.Empty;

        public int Calories { get; set; }
        public int Proteins { get; set; }

        public double AverageRating { get; set; }
        public int ReviewCount { get; set; }
    }
}
