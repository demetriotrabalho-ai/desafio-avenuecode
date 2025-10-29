package dbrainlab.avenuecode.core.dto;

public record WeatherForecastDto(
        Double latitude,
        Double longitude,
        WeatherForecastHourlyDto hourly
) {
}
