package dbrainlab.avenuecode.core.boundary;

import dbrainlab.avenuecode.core.dto.GeographicCoordinatesDto;
import dbrainlab.avenuecode.core.dto.WeatherForecastDto;

public interface GetWeatherForecastBoundary {

    WeatherForecastDto execute(final GeographicCoordinatesDto geographicCoordinates);

}
