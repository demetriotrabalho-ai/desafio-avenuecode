package dbrainlab.avenuecode.core.service;

import dbrainlab.avenuecode.core.boundary.GetWeatherForecastBoundary;
import dbrainlab.avenuecode.core.dto.GeographicCoordinatesDto;
import dbrainlab.avenuecode.core.dto.WeatherForecastDto;
import dbrainlab.avenuecode.core.dto.WeatherForecastHourlyDto;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class GetCurrentDayWeatherForecastServiceTest {

    @InjectMocks
    GetCurrentDayWeatherForecastService service;
    @Mock
    GetWeatherForecastBoundary getWeatherForecastBoundary;

    @Test
    void test_if_boundary_is_called() {
        final var coordinates = new GeographicCoordinatesDto(null, null);
        final var hourlyForecast = new WeatherForecastHourlyDto(getTimes(), getTemperatures());
        final var forecast = new WeatherForecastDto(12.34, 23.45, hourlyForecast);
        when(getWeatherForecastBoundary.execute(coordinates)).thenReturn(forecast);

        service.execute(coordinates);

        verify(getWeatherForecastBoundary, times(1)).execute(coordinates);
    }

    @Test
    void test_if_current_temperature_is_correct() {
        final var fixedDate = LocalTime.of(10, 0, 0);
        final var coordinates = new GeographicCoordinatesDto(null, null);
        final var hourlyForecast = new WeatherForecastHourlyDto(getTimes(), getTemperatures());
        final var forecast = new WeatherForecastDto(12.34, 23.45, hourlyForecast);

        try (MockedStatic<LocalTime> mockedStatic = mockStatic(LocalTime.class)) {
            mockedStatic.when(LocalTime::now).thenReturn(fixedDate);
            when(getWeatherForecastBoundary.execute(coordinates)).thenReturn(forecast);

            final var currentDayForecast = service.execute(coordinates);

            assertEquals(10.0, currentDayForecast.currentTemperature());
        }
    }

    @Test
    void test_if_lowest_temperature_is_correct() {
        final var fixedDate = LocalTime.of(10, 0, 0);
        final var coordinates = new GeographicCoordinatesDto(null, null);
        final var hourlyForecast = new WeatherForecastHourlyDto(getTimes(), getTemperatures());
        final var forecast = new WeatherForecastDto(12.34, 23.45, hourlyForecast);

        try (MockedStatic<LocalTime> mockedStatic = mockStatic(LocalTime.class)) {
            mockedStatic.when(LocalTime::now).thenReturn(fixedDate);
            when(getWeatherForecastBoundary.execute(coordinates)).thenReturn(forecast);

            final var currentDayForecast = service.execute(coordinates);

            assertEquals(0.0, currentDayForecast.lowestTemperature());
        }
    }

    @Test
    void test_if_highest_temperature_is_correct() {
        final var fixedDate = LocalTime.of(10, 0, 0);
        final var coordinates = new GeographicCoordinatesDto(null, null);
        final var hourlyForecast = new WeatherForecastHourlyDto(getTimes(), getTemperatures());
        final var forecast = new WeatherForecastDto(12.34, 23.45, hourlyForecast);

        try (MockedStatic<LocalTime> mockedStatic = mockStatic(LocalTime.class)) {
            mockedStatic.when(LocalTime::now).thenReturn(fixedDate);
            when(getWeatherForecastBoundary.execute(coordinates)).thenReturn(forecast);

            final var currentDayForecast = service.execute(coordinates);

            assertEquals(23.0, currentDayForecast.highestTemperature());
        }
    }

    private List<LocalTime> getTimes() {
        return
            List.of(
                LocalTime.of(0, 0),
                LocalTime.of(1, 0),
                LocalTime.of(2, 0),
                LocalTime.of(3, 0),
                LocalTime.of(4, 0),
                LocalTime.of(5, 0),
                LocalTime.of(6, 0),
                LocalTime.of(7, 0),
                LocalTime.of(8, 0),
                LocalTime.of(9, 0),
                LocalTime.of(10, 0),
                LocalTime.of(11, 0),
                LocalTime.of(12, 0),
                LocalTime.of(13, 0),
                LocalTime.of(14, 0),
                LocalTime.of(15, 0),
                LocalTime.of(16, 0),
                LocalTime.of(17, 0),
                LocalTime.of(18, 0),
                LocalTime.of(19, 0),
                LocalTime.of(20, 0),
                LocalTime.of(21, 0),
                LocalTime.of(22, 0),
                LocalTime.of(23, 0)
            );
    }

    private List<Double> getTemperatures() {
        return
            List.of(
                    0.0,
                1.0,
                2.0,
                3.0,
                4.0,
                5.0,
                6.0,
                7.0,
                8.0,
                9.0,
                10.0,
                11.0,
                12.0,
                13.0,
                14.0,
                15.0,
                16.0,
                17.0,
                18.0,
                19.0,
                20.0,
                21.0,
                22.0,
                23.0
            );
    }

}
