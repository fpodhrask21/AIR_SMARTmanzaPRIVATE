using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Business.Models.Menu
{
    public class MenuDetailsDto
    {
        public int Id { get; set; }
        public DateTime Date { get; set; }
        public string MealType { get; set; } = string.Empty;
        public string Name { get; set; } = string.Empty;
        public List<MealInMenuDto> Meals { get; set; } = new();
    }
}
