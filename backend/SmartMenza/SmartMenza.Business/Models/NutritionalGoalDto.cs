using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Business.Models
{
    public class NutritionalGoalDto
    {
        public int DailyCalories { get; set; }
        public int DailyProtein { get; set; }
        public int DailyFat { get; set; }
        public int DailyCarbs { get; set; }
        public int? DailySugar { get; set; } 
        public int? DailySalt { get; set; }

        public int UserId { get; set; }
    }
}
