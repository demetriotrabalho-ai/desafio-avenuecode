package dbrainlab.avenuecode.core.service;

import dbrainlab.avenuecode.core.boundary.GetGeographicCoordinatesFromZipCodeBoundary;
import dbrainlab.avenuecode.core.dto.GeographicCoordinatesDto;
import dbrainlab.avenuecode.core.exception.GeographicCoordinatesNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class GetGeographicCoordinatesFromZipCodeService {

    private final GetGeographicCoordinatesFromZipCodeBoundary getGeographicCoordinatesFromZipCodeBoundary;

    public GeographicCoordinatesDto execute(final String zipCode) {
        final var coordinates = getGeographicCoordinatesFromZipCodeBoundary.execute(zipCode);
        if (Objects.isNull(coordinates)) {
            throw new GeographicCoordinatesNotFoundException();
        }
        return coordinates;
    }

}
