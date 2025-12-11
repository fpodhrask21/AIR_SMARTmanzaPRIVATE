using Microsoft.EntityFrameworkCore;
using Microsoft.Extensions.DependencyInjection;
using NuGet.Protocol.Core.Types;
using SmartMenza.Business.Services;
using SmartMenza.Business.Services.Menu;
using SmartMenza.Business.Services.NutritionalGoal;
using SmartMenza.Business.Services.Review;
using SmartMenza.Business.Services.ReviewReport;
using SmartMenza.Data;
using SmartMenza.Data.Entities;
using SmartMenza.Data.Generic;

var builder = WebApplication.CreateBuilder(args);

// Add services to the container.
builder.Services.AddControllers();

// Learn more about configuring Swagger/OpenAPI at https://aka.ms/aspnetcore/swashbuckle
builder.Services.AddEndpointsApiExplorer();
builder.Services.AddSwaggerGen();

// Dependency Injection of services
builder.Services.AddScoped<IReviewService, ReviewService>();
builder.Services.AddScoped<IMenuService, MenuService>();
builder.Services.AddScoped<INutritionalGoalService, NutritionalGoalService>();
builder.Services.AddScoped<IReviewReportService, ReviewReportService>();

//Repositories
builder.Services.AddScoped(typeof(IRepository<>), typeof(Repository<>));
builder.Services.AddScoped<IRepository<Review>, Repository<Review>>();
builder.Services.AddScoped<IRepository<NutritionGoal>, Repository<NutritionGoal>>();
builder.Services.AddScoped<IRepository<ReviewReport>, Repository<ReviewReport>>();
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
    app.UseSwagger();
    app.UseSwaggerUI();
}

app.UseHttpsRedirection();

app.UseAuthorization();

app.MapControllers();

app.Run();
