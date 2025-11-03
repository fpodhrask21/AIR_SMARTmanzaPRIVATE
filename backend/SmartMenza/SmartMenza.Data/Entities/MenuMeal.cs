using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Data.Entities
{
    public class MenuMeal
    {
        public int Id { get; set; }

        public int MenuId { get; set; }
        public Menu Menu { get; set; } = null!;

        public int MealId { get; set; }
        public Meal Meal { get; set; } = null!;
    }
}
