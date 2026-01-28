using System.Text.Json.Serialization;

namespace SmartMenza.Business.Enums
{
    [JsonConverter(typeof(JsonStringEnumConverter))]
    public enum Sex
    {
        Male = 'M',
        Female = 'F'
    }
}
