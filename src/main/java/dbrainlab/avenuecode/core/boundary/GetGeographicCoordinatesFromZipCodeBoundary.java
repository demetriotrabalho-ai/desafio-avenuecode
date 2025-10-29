package dbrainlab.avenuecode.core.boundary;

import dbrainlab.avenuecode.core.dto.GeographicCoordinatesDto;

public interface GetGeographicCoordinatesFromZipCodeBoundary {

    GeographicCoordinatesDto execute(final String zipCode);

}
