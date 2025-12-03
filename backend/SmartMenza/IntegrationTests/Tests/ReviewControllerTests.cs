using System.Net;
using System.Net.Http.Json;
using Microsoft.AspNetCore.Mvc.Testing;
using SmartMenza.Business.Models.Review;
using Xunit;

public class ReviewControllerIntegrationTests
    : IClassFixture<WebApplicationFactory<TestWebApplicationFactory>>
{
    private readonly HttpClient _client;

    public ReviewControllerIntegrationTests(WebApplicationFactory<TestWebApplicationFactory> factory)
    {
        _client = factory.CreateClient();
    }

    // GET /api/review/{mealId}
    [Fact]
    public async Task GetReviews_ReturnsOk_WhenReviewsExist()
    {
        // Arrange
        int mealId = 1;

        // Act
        var response = await _client.GetAsync($"/api/review/{mealId}");

        // Assert
        Assert.Equal(HttpStatusCode.OK, response.StatusCode);

        var data = await response.Content.ReadFromJsonAsync<List<ReviewResponseDto>>();
        Assert.NotNull(data);
    }

    // POST /api/review
    [Fact]
    public async Task CreateReview_ReturnsOk_WhenReviewIsCreated()
    {
        // Arrange
        var review = new ReviewCreateDto
        {
            MealId = 2,
            UserId = 10,
            Rating = 4,
            Comment = "Good meal!"
        };

        // Act
        var response = await _client.PostAsJsonAsync("/api/review", review);

        // Assert
        Assert.Equal(HttpStatusCode.OK, response.StatusCode);

        var created = await response.Content.ReadFromJsonAsync<ReviewCreateDto>();
        Assert.NotNull(created);
        Assert.Equal(review.MealId, created.MealId);
    }

    // PUT /api/review/{reviewId}
    [Fact]
    public async Task UpdateReview_ReturnsOk_WhenUpdated()
    {
        // Arrange
        int reviewId = 1;
        var updatedReview = new ReviewCreateDto
        {
            MealId = 1,
            UserId = 5,
            Rating = 5,
            Comment = "Updated comment"
        };

        // Act
        var response = await _client.PutAsJsonAsync($"/api/review/{reviewId}", updatedReview);

        // Assert
        Assert.Equal(HttpStatusCode.OK, response.StatusCode);
    }

    // DELETE /api/review/{mealId}/{userId}
    [Fact]
    public async Task DeleteReview_ReturnsNoContent()
    {
        // Arrange
        int mealId = 1;
        int userId = 5;

        // Act
        var response = await _client.DeleteAsync($"/api/review/{mealId}/{userId}");

        // Assert
        Assert.Equal(HttpStatusCode.NoContent, response.StatusCode);
    }
}
