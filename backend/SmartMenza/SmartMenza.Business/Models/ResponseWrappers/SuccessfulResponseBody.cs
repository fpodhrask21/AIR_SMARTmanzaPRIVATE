namespace SmartMenza.Business.Models.ResponseWrappers
{
    public class SuccessfulResponseBody<T>
    {
        public bool Success { get; set; } = true;
        public string Message { get; set; } = "OK";
        public List<T> Data { get; set; }

        public SuccessfulResponseBody(List<T> data)
        {
            Data = data;
        }

        public SuccessfulResponseBody(T singleValue)
        {
            Data = new List<T> { singleValue };
        }
    }

}
