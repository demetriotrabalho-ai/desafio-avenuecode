package dbrainlab.avenuecode.core.service;

import dbrainlab.avenuecode.core.boundary.GetWeatherForecastBoundary;
import dbrainlab.avenuecode.core.dto.CurrentDayWeatherForecastDto;
import dbrainlab.avenuecode.core.dto.GeographicCoordinatesDto;
import dbrainlab.avenuecode.core.exception.UnableToFindPeakTemperatureException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalTime;

@Service
@RequiredArgsConstructor
public class GetCurrentDayWeatherForecastService {

    private final GetWeatherForecastBoundary getWeatherForecastBoundary;

    public CurrentDayWeatherForecastDto execute(final GeographicCoordinatesDto geographicCoordinates) {
        final var weatherForecast = getWeatherForecastBoundary.execute(geographicCoordinates);
        final var currentTime = LocalTime.now().getHour();
        final var temperatures = weatherForecast.hourly().temperature_2m();
        final var currentTemperature = temperatures.get(currentTime);
        final var highestTemperature =
            temperatures
                .stream()
                    .mapToDouble(v -> v)
                    .max()
                    .orElseThrow(UnableToFindPeakTemperatureException::new);
        final var lowestTemperature =
            temperatures
                .stream()
                    .mapToDouble(v -> v)
                    .min()
                    .orElseThrow(UnableToFindPeakTemperatureException::new);
        return
            CurrentDayWeatherForecastDto
                .builder()
                    .currentTemperature(currentTemperature)
                    .lowestTemperature(lowestTemperature)
                    .highestTemperature(highestTemperature)
                .build();
    }

}
