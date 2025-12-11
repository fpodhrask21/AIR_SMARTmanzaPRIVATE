using System;
using System.Collections.Generic;
using System.ComponentModel.DataAnnotations;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Business.Models.Review
{
    public class ReviewUpdateDto
    {
        [Required]
        public int UserId { get; set; }        // privremeno!

        public string Comment { get; set; } = string.Empty;

        [Range(1, 5)]   
        public int Rating { get; set; }

        public bool IsHidden { get; set; }
    }
}
