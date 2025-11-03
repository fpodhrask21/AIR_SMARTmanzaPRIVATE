using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Data.Entities
{
    public class Student
    {
        public int id { get; set; }
        public string FirstName { get; set; } 
        public string LastName { get; set; }
        public string Email { get; set; }
        public string PasswordHash { get; set; }
        public string LoginType { get; set; }

        public ICollection<NutritionGoal> NutritionGoals { get; set; } = new List<NutritionGoal>();
        public ICollection<Review> Reviews { get; set; } = new List<Review>();

    }
}
