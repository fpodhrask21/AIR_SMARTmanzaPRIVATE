using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Business.Models.Review
{
    public class ReviewResponseDto
    {
        public int Id { get; set; }
        public DateTime Date { get; set; }
        public string Comment { get; set; } = string.Empty;
        public int Rating { get; set; }

        public int UserId { get; set; }
        public string UserName { get; set; } = string.Empty;

        public int MealId { get; set; }
        public string MealName { get; set; } = string.Empty;
    }
}
