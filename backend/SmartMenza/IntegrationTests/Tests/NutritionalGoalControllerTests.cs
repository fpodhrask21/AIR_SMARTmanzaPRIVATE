using FluentAssertions;
using SmartMenza.Business.Models;
using System.Net;
using System.Net.Http.Json;

public class NutritionalGoalControllerTests : IClassFixture<TestWebApplicationFactory>
{
    private readonly HttpClient _client;

    public NutritionalGoalControllerTests(TestWebApplicationFactory factory)
    {
        _client = factory.CreateClient();
    }

    [Fact]
    public async Task GetAllNutritionalGoals_ReturnsOk()
    {
        // Act
        var response = await _client.GetAsync("/api/NutritionalGoal");

        // Assert
        response.StatusCode.Should().Be(HttpStatusCode.OK);

        var data = await response.Content.ReadFromJsonAsync<List<NutritionalGoalDto>>();
        data.Should().NotBeNull();
    }

    [Fact]
    public async Task CreateNutritionalGoal_ReturnsOk()
    {
        var newGoal = new NutritionalGoalDto
        {
            DailyCalories = 2500,
            DailyProtein = 150,
            DailyFat = 70,
            UserId = 2
        };

        var response = await _client.PostAsJsonAsync("/api/NutritionalGoal", newGoal);

        response.StatusCode.Should().Be(HttpStatusCode.OK);

        var result = await response.Content.ReadFromJsonAsync<NutritionalGoalDto>();
        result.UserId.Should().Be(10);
    }

    [Fact]
    public async Task UpdateNutritionalGoal_ShouldReturnOk_WhenGoalExists()
    {
        // Arrange
        int userId = 2;

        var updateDto = new NutritionalGoalDto
        {
            UserId = userId,
            DailyCalories = 22,
            DailyProtein = 15,
            DailyFat = 8
        };

        // Act
        var response = await _client.PutAsJsonAsync($"/api/NutritionalGoal/{userId}", updateDto);

        // Assert
        response.StatusCode.Should().Be(HttpStatusCode.OK);

        var updated = await response.Content.ReadFromJsonAsync<NutritionalGoalDto>();
        updated.Should().NotBeNull();
        updated.DailyCalories.Should().Be(2200);
        updated.DailyProtein.Should().Be(150);
        updated.DailyFat.Should().Be(80);
    }

    [Fact]
    public async Task DeleteNutritionalGoal_ReturnsNoContent()
    {
        int userId = 2;

        var response = await _client.DeleteAsync($"/api/NutritionalGoal/{userId}");

        response.StatusCode.Should().Be(HttpStatusCode.NoContent);
    }

}
