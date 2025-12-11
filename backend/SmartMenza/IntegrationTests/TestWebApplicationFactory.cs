using Microsoft.AspNetCore.Hosting;
using Microsoft.AspNetCore.Mvc.Testing;
using Microsoft.EntityFrameworkCore;
using Microsoft.Extensions.DependencyInjection;
using Microsoft.VisualStudio.TestPlatform.TestHost;
using SmartMenza.API;
using SmartMenza.Data;

public class TestWebApplicationFactory : WebApplicationFactory<Program>
{
    protected override void ConfigureWebHost(IWebHostBuilder builder)
    {
        builder.ConfigureServices(services =>
        {
            // Ukloni pravu bazu
            var descriptor = services.SingleOrDefault(
                d => d.ServiceType == typeof(DbContextOptions<SmartMenzaContext>));

            if (descriptor != null)
                services.Remove(descriptor);

            // Dodaj InMemory bazu za testiranje
            services.AddDbContext<SmartMenzaContext>(options =>
            {
                options.UseInMemoryDatabase("TestDb");
            });
        });
    }
}
