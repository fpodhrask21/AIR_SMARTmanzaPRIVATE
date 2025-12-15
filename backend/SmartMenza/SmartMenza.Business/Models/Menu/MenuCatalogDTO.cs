using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Business.Models.Menu
{
    public class MenuCatalogDto
    {
        public int MenuId { get; set; }
        public List<MealInMenuLiteDto> Meals { get; set; } = new();
    }
}
