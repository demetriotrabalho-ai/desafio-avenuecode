package dbrainlab.avenuecode.infrastructure.entrypoint.controller.mapper;

import dbrainlab.avenuecode.core.dto.CurrentDayWeatherForecastDto;
import dbrainlab.avenuecode.infrastructure.entrypoint.controller.response.WeatherForecastResponseBody;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MapCurrentDayWeatherForecastDtoToWeatherForecastResponseBody {

    WeatherForecastResponseBody execute(CurrentDayWeatherForecastDto source);

}
