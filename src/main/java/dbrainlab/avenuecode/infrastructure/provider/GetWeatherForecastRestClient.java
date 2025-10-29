package dbrainlab.avenuecode.infrastructure.provider;

import dbrainlab.avenuecode.core.boundary.GetWeatherForecastBoundary;
import dbrainlab.avenuecode.core.dto.GeographicCoordinatesDto;
import dbrainlab.avenuecode.core.dto.WeatherForecastDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class GetWeatherForecastRestClient implements GetWeatherForecastBoundary {

    @Value("${integration.external.forecast.url}")
    private String baseUri;

    @Override
    public WeatherForecastDto execute(final GeographicCoordinatesDto geographicCoordinates) {
        final var uri = getUri(geographicCoordinates);
        return
            RestClient
                .create()
                .get()
                .uri(uri)
                .retrieve()
                .body(WeatherForecastDto.class);
    }

    private String getUri(final GeographicCoordinatesDto geographicCoordinates) {
        final var longitude = geographicCoordinates.lon();
        final var latitude = geographicCoordinates.lat();
        return baseUri + String.format("?forecast_days=1&longitude=%s&latitude=%s&hourly=temperature_2m", longitude, latitude);
    }

}
