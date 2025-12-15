using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Business.Models.Menu
{
    public class DailyMenuListDto
    {
        public int DailyMenuId { get; set; }
        public int MenuId { get; set; }
        public DateTime Date { get; set; }
        public string MealType { get; set; } = string.Empty;
        public List<MealInMenuDto> Meals { get; set; } = new();
    }
}
