using Microsoft.AspNetCore.Mvc;

namespace SmartMenza.API.Controllers
{
    public class NutritionalGoalController : Controller
    {
        public IActionResult Index()
        {
            return View();
        }
    }
}
