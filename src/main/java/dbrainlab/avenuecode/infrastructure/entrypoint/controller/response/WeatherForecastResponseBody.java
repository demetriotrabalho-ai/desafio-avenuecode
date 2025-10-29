package dbrainlab.avenuecode.infrastructure.entrypoint.controller.response;

public record WeatherForecastResponseBody(
        Double currentTemperature,
        Double lowestTemperature,
        Double highestTemperature
) {
}
