using AutoMapper;
using Microsoft.EntityFrameworkCore;
using SmartMenza.Business.Models.Statistics;
using SmartMenza.Data.Entities;
using SmartMenza.Data.Generic;
using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

namespace SmartMenza.Business.Services.Statistics
{
    public class StatisticsService : IStatisticsService
    {
        private readonly IRepository<Data.Entities.Meal> _mealRepository;
        private readonly IRepository<Data.Entities.Review> _reviewRepository;
        private readonly IMapper _mapper;


        public StatisticsService(IRepository<Data.Entities.Meal> mealRepository, IRepository<Data.Entities.Review> reviewRepository, IMapper mapper)
        {
            _mealRepository = mealRepository;
            _reviewRepository = reviewRepository;
            _mapper = mapper;   
        }

        public async Task<List<MostReviewedMealsStatisticsDto>> GetMostReviewedMealsAsync()
        {
            var reviews = await _reviewRepository.GetAll()
                .Include(r => r.Meal)
                .ToListAsync();

            var result = reviews
                .GroupBy(r => new { r.MealId, r.Meal.Name })
                .Select(g => new MostReviewedMealsStatisticsDto
                {
                    MealId = g.Key.MealId,
                    MealName = g.Key.Name,
                    AverageRating = g.Average(r => r.Rating),
                    ReviewsCount = g.Count()
                })
                .OrderByDescending(dto => dto.ReviewsCount)
                .Take(10)
                .ToList();  

            return _mapper.Map<List<MostReviewedMealsStatisticsDto>>(result);

        }


        public async Task<List<RatedMealDto>> GetTopRatedMealsAsync()
        {
            var reviews = await _reviewRepository.GetAll()
                .Include(r => r.Meal)
                .ToListAsync();

            var topRatedMeals = reviews
                .GroupBy(r => new { r.MealId, r.Meal.Name })
                .Select(g => new RatedMealDto
                {
                    MealId = g.Key.MealId,
                    MealName = g.Key.Name,
                    AverageRating = g.Average(r => r.Rating)
                })
                .OrderByDescending(dto => dto.AverageRating)
                .Take(10)
                .ToList();

            return _mapper.Map<List<RatedMealDto>>(topRatedMeals);
        }

        public async Task<List<RatedMealDto>> GetWorstRatedMealsAsync()
        {
            return await _reviewRepository.GetAll()
                .Include(r => r.Meal)
                .GroupBy(r => new { r.MealId, r.Meal.Name })
                .Select(g => new RatedMealDto
                {
                    MealId = g.Key.MealId,
                    MealName = g.Key.Name,
                    AverageRating = Math.Round(g.Average(r => r.Rating), 2),
                })
                .OrderBy(x => x.AverageRating)
                .Take(5)
                .ToListAsync();
        }




        public async Task<List<ProblematicMealDto>> GetMostProblematicMealAsync()
        {
            //jela koja imaju najvise ocjena, a slabi rating

            var reviews = await _reviewRepository.GetAll()
                .Include(r => r.Meal)
                .ToListAsync();

            var problematicMeals = reviews 
                .GroupBy(r => new { r.MealId, r.Meal.Name })
                .Select(g => new ProblematicMealDto
                {
                    MealId = g.Key.MealId,
                    MealName = g.Key.Name,
                    AverageRating = g.Average(r => r.Rating),
                    ReviewsCount = g.Count()
                })
                .Where(dto => dto.AverageRating < 3 && dto.ReviewsCount >= 1) // Definicija problematičnog jela: prosječna ocjena ispod 3 i veliki broj recenzija (za testiranje mali)
                .OrderByDescending(dto => dto.ReviewsCount)
                .Take(5)
                .ToList();

            return _mapper.Map<List<ProblematicMealDto>>(problematicMeals);
        }

        public async Task<StatisticsExportDto> GetExportStatisticsAsync(DateTime from, DateTime to)
        {
            var reviews = await _reviewRepository
                .GetAll()
                .Where(r => r.Date >= from && r.Date <= to)
                .Include(r => r.Meal)
                .ToListAsync();

            return new StatisticsExportDto
            {
                From = from,
                To = to,
                TotalReviews = reviews.Count,

                //Najpopularnija jela (top x po broju recenzija)
                MostReviewedMeals = reviews
                    .GroupBy(r => r.Meal)
                    .Select(g => new MostReviewedMealsStatisticsDto
                    {
                        MealId = g.Key.Id,
                        MealName = g.Key.Name,
                        ReviewsCount = g.Count(),
                        AverageRating = g.Average(r => r.Rating)
                    })
                    .OrderByDescending(x => x.ReviewsCount)
                    .Take(10)
                    .ToList(),

                //Najbolje ocijenjena (min x recenzija)
                TopRatedMeals = reviews
                    .GroupBy(r => r.Meal)
                    .Where(g => g.Count() >= 1) //filter
                    .Select(g => new RatedMealDto
                    {
                        MealName = g.Key.Name,
                        AverageRating = g.Average(r => r.Rating)
                    })
                    .OrderByDescending(x => x.AverageRating)
                    .Take(5)
                    .ToList(),

                //Najlošije ocijenjena (min x recenzija)
                LowestRatedMeals = reviews
                    .GroupBy(r => r.Meal)
                    .Where(g => g.Count() >= 1) //filter
                    .Select(g => new RatedMealDto
                    {
                        MealName = g.Key.Name,
                        AverageRating = g.Average(r => r.Rating)
                    })
                    .OrderBy(x => x.AverageRating)
                    .Take(5)
                    .ToList()
            };
        }

    }
}
