package dbrainlab.avenuecode.core.dto;

import lombok.Builder;

@Builder
public record GetWeatherForecastForZipCodeFilterDto(
        String zipCode
) {
}
