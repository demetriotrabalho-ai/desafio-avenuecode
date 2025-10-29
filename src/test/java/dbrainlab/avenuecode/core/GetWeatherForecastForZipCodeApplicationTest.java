package dbrainlab.avenuecode.core;

import dbrainlab.avenuecode.core.dto.GetWeatherForecastForZipCodeFilterDto;
import dbrainlab.avenuecode.core.service.GetCurrentDayWeatherForecastService;
import dbrainlab.avenuecode.core.service.GetGeographicCoordinatesFromZipCodeService;
import dbrainlab.avenuecode.core.service.ValidateZipCodeService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class GetWeatherForecastForZipCodeApplicationTest {

    @InjectMocks
    GetWeatherForecastForZipCodeApplication application;
    @Mock
    ValidateZipCodeService validateZipCodeService;
    @Mock
    GetGeographicCoordinatesFromZipCodeService getGeographicCoordinatesFromZipCodeService;
    @Mock
    GetCurrentDayWeatherForecastService getCurrentDayWeatherForecastService;

    @Test
    void test_if_algorithm_is_correct() {
        final var zipCode = "30160000";
        final var zipCodeFilter =
            GetWeatherForecastForZipCodeFilterDto
                .builder()
                    .zipCode(zipCode)
                .build();

        application.execute(zipCodeFilter);
        verify(validateZipCodeService, times(1)).execute(zipCode);
        verify(getGeographicCoordinatesFromZipCodeService, times(1)).execute(zipCode);
        verify(getCurrentDayWeatherForecastService, times(1)).execute(null);
    }

}
