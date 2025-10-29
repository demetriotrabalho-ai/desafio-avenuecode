package dbrainlab.avenuecode.core;

import dbrainlab.avenuecode.core.dto.CurrentDayWeatherForecastDto;
import dbrainlab.avenuecode.core.dto.GetWeatherForecastForZipCodeFilterDto;
import dbrainlab.avenuecode.core.service.GetCurrentDayWeatherForecastService;
import dbrainlab.avenuecode.core.service.GetGeographicCoordinatesFromZipCodeService;
import dbrainlab.avenuecode.core.service.ValidateZipCodeService;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetWeatherForecastForZipCodeApplication {

    private final ValidateZipCodeService validateZipCodeService;
    private final GetGeographicCoordinatesFromZipCodeService getGeographicCoordinatesFromZipCodeService;
    private final GetCurrentDayWeatherForecastService getCurrentDayWeatherForecastService;

    @Cacheable("forecastCache")
    public CurrentDayWeatherForecastDto execute(final GetWeatherForecastForZipCodeFilterDto filter) {
        final var zipCode = filter.zipCode();
        validateZipCodeService.execute(zipCode);
        final var geographicCoordinates = getGeographicCoordinatesFromZipCodeService.execute(zipCode);
        return getCurrentDayWeatherForecastService.execute(geographicCoordinates);
    }

}
