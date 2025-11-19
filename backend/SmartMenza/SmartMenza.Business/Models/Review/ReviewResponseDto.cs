using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Business.Models.Review
{
    public class ReviewResponseDto
    {
        public int Rating { get; set; }
        public string Comment { get; set; }
        public string UserId { get; set; }
        public string MealId { get; set; }
    }
}
