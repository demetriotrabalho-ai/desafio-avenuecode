package dbrainlab.avenuecode.core.dto;

import java.time.LocalTime;
import java.util.List;

public record WeatherForecastHourlyDto(
        List<LocalTime> time,
        List<Double> temperature_2m
) {
}
