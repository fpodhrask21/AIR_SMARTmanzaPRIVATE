using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Data.Entities
{
    public class NutritionalValue
    {
        public int Id { get; set; }
        public double Calories { get; set; }
        public double Protein { get; set; }
        public double Fat { get; set; }

        public int MealId { get; set; }
        public Meal Meal { get; set; } = null!;
    }

}
