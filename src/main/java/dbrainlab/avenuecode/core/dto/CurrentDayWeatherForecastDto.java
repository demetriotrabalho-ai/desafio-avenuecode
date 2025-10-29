package dbrainlab.avenuecode.core.dto;

import lombok.Builder;

@Builder
public record CurrentDayWeatherForecastDto(
        Double currentTemperature,
        Double lowestTemperature,
        Double highestTemperature
) {
}
