package dbrainlab.avenuecode.infrastructure.entrypoint.controller;

import dbrainlab.avenuecode.core.GetWeatherForecastForZipCodeApplication;
import dbrainlab.avenuecode.core.dto.GetWeatherForecastForZipCodeFilterDto;
import dbrainlab.avenuecode.infrastructure.entrypoint.controller.mapper.MapCurrentDayWeatherForecastDtoToWeatherForecastResponseBody;
import dbrainlab.avenuecode.infrastructure.entrypoint.controller.response.WeatherForecastResponseBody;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/weather-forecasts")
@RequiredArgsConstructor
public class GetWeatherForecastController {

    private final GetWeatherForecastForZipCodeApplication getWeatherForecastForZipCodeApplication;
    private final MapCurrentDayWeatherForecastDtoToWeatherForecastResponseBody mapCurrentDayWeatherForecastDtoToWeatherForecastResponseBody;

    @GetMapping
    public ResponseEntity<WeatherForecastResponseBody> execute(@RequestParam final String zipCode) {
        final var zipCodeFilter =
            GetWeatherForecastForZipCodeFilterDto
                .builder()
                    .zipCode(zipCode)
                .build();
        final var weatherForecast = getWeatherForecastForZipCodeApplication.execute(zipCodeFilter);
        final var responseBody = mapCurrentDayWeatherForecastDtoToWeatherForecastResponseBody.execute(weatherForecast);
        return ResponseEntity.ok(responseBody);
    }

}
