namespace SmartMenza.Business.Models.User
{
    public class UserDataDto
    {
        public int UserId { get; set; }
        public double Height { get; set; }
        public double Weight { get; set; }
        public int Age { get; set; }
        public double WeightGoal { get; set; }
    }

    public class UserDataUpsertDto
    {
        public double Height { get; set; }
        public double Weight { get; set; }
        public int Age { get; set; }
        public double WeightGoal { get; set; }
    }
}
