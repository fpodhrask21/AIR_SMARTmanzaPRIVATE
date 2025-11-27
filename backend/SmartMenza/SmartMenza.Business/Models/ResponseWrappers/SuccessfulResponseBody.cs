using System;
using System.Collections.Generic;
using System.Linq;
using System.Text;
using System.Threading.Tasks;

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
    }
}
