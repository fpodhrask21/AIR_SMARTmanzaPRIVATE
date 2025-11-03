using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Data.Entities
{
    public class Review
    {
        public int Id { get; set; }
        public DateTime Date { get; set; }
        public string Comment { get; set; }
        public int Rating { get; set; }

        public int StudentId { get; set; }
        public Student Student { get; set; } = null!;
        public int MealId { get; set; }
        public Meal Meal { get; set; } = null!;
    }

}
