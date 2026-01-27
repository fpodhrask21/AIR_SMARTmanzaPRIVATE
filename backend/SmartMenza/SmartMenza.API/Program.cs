using Microsoft.EntityFrameworkCore;
using SmartMenza.Business.Services;
using SmartMenza.Business.Services.Authentication;
using SmartMenza.Business.Services.Authentication.Strategies;
using SmartMenza.Business.Services.Meal;
using SmartMenza.Business.Services.Menu;
using SmartMenza.Business.Services.NutritionalGoal;
using SmartMenza.Business.Services.Recommendation;
using SmartMenza.Business.Services.Review;
using SmartMenza.Business.Services.ReviewReport;
using SmartMenza.Business.Services.Statistics;
using SmartMenza.Business.Services.User;
using SmartMenza.Business.Services.UserData;
using SmartMenza.Data;
using SmartMenza.Data.Entities;
using SmartMenza.Data.Generic;

var builder = WebApplication.CreateBuilder(args);

Console.WriteLine("ENV=" + builder.Environment.EnvironmentName);
Console.WriteLine("CS=" + builder.Configuration.GetConnectionString("SmartMenzaDb"));


// Add services to the container.
builder.Services.AddControllers();

// Learn more about configuring Swagger/OpenAPI at https://aka.ms/aspnetcore/swashbuckle
builder.Services.AddEndpointsApiExplorer();
builder.Services.AddSwaggerGen();

// Dependency Injection of services
builder.Services.AddScoped<IReviewService, ReviewService>();
builder.Services.AddScoped<IUserService, UserService>();
builder.Services.AddScoped<IAuthService, AuthService>();
builder.Services.AddScoped<IJwtService, JwtService>(); // Mora postojati implementacija

builder.Services.AddScoped<IMenuService, MenuService>();
builder.Services.AddScoped<INutritionalGoalService, NutritionalGoalService>();
builder.Services.AddScoped<IReviewReportService, ReviewReportService>();
builder.Services.AddScoped<IStatisticsService, StatisticsService>();
builder.Services.AddScoped<IStatisticsExportService, StatisticsExportService>();
builder.Services.AddScoped<IRepository<Role>, Repository<Role>>();
builder.Services.AddScoped<IAuthStrategy, StandardAuthStrategy>();
builder.Services.AddScoped<IMealService, MealService>();
builder.Services.AddScoped<IAuthStrategy, GoogleAuthStrategy>();
builder.Services.AddScoped<IRecommendationService, RecommendationService>();


//Repositories
builder.Services.AddScoped(typeof(IRepository<>), typeof(Repository<>));
builder.Services.AddScoped<IRepository<Review>, Repository<Review>>();
builder.Services.AddScoped<IRepository<NutritionGoal>, Repository<NutritionGoal>>();
builder.Services.AddScoped<IRepository<ReviewReport>, Repository<ReviewReport>>();
builder.Services.AddScoped<IRepository<User>, Repository<User>>();
builder.Services.AddScoped<IRepository<UserAuthProvider>, Repository<UserAuthProvider>>();
builder.Services.AddScoped<IUserDataService, UserDataService>();

// Database
builder.Services.AddDbContext<SmartMenzaContext>(options =>
{
    options.UseSqlServer(builder.Configuration.GetConnectionString("SmartMenzaDb"));
});

// AutoMapper
// Provide an explicit configuration lambda to resolve the overload ambiguity.
builder.Services.AddAutoMapper(cfg => { }, AppDomain.CurrentDomain.GetAssemblies());

var app = builder.Build();

// Configure the HTTP request pipeline.
if (app.Environment.IsDevelopment())
{
    Console.WriteLine("Development environment");
    app.UseSwagger();
    app.UseSwaggerUI();
}

app.UseHttpsRedirection();

app.UseAuthorization();

app.MapControllers();

app.Run();
