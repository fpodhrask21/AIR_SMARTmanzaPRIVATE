using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Data.Entities
{
    public class Menu
    {
        public int Id { get; set; }
        public DateTime Date { get; set; }
        public string MealType { get; set; }

        public ICollection<MenuMeal> MenuMeals { get; set; } = new List<MenuMeal>();

        public int EmployeeId { get; set; }
        public Employee Employee { get; set; } = null!;
    }
}
