using System;
using System.Collections.Generic;
using System.ComponentModel.DataAnnotations;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Business.Models.Review
{
    public class ReviewCreateDto
    {
        [Required]
        [Range(1, int.MaxValue)]
        public int UserId { get; set; }// izmijeniti nakon implementacije tokena

        [Required]
        [Range(1, int.MaxValue)]
        public int MealId { get; set; }

        [Required]
        public string Comment { get; set; } = string.Empty;

        [Required]
        [Range(1, 5)]
        public int Rating { get; set; }
    }
}
