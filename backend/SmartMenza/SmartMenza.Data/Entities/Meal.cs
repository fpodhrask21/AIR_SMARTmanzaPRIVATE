using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Data.Entities
{
    public class Meal
    {
        public int Id { get; set; }
        public required string Name { get; set; }
        public string Description { get; set; }
        public string ImageUrl { get; set; }
        public string Category { get; set; }

        public ICollection<MenuMeal> MenuMeals { get; set; } = new List<MenuMeal>();
        public NutritionalValue NutritionalValue { get; set; } = null!;
        public ICollection<Review> Reviews { get; set; } = new List<Review>();
    }
}
