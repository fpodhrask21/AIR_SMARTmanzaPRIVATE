using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Business.Models.Review
{
    public class ReviewUpdateDto
    {
        public int UserId { get; set; }        // privremeno!
        public string Comment { get; set; } = string.Empty;
        public int Rating { get; set; }
    }
}
