package dbrainlab.avenuecode.infrastructure.provider;

import dbrainlab.avenuecode.core.boundary.GetGeographicCoordinatesFromZipCodeBoundary;
import dbrainlab.avenuecode.core.dto.GeographicCoordinatesDto;
import dbrainlab.avenuecode.core.exception.GeographicCoordinatesNotFoundException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Objects;

@Service
public class GetGeographicCoordinatesFromZipCodeRestClient implements GetGeographicCoordinatesFromZipCodeBoundary {

    @Value("${integration.external.coordinates.url}")
    private String baseUri;

    @Override
    public GeographicCoordinatesDto execute(String zipCode) {
        final var uri = getUri(zipCode);
        final var coordinates =
            RestClient
                .create()
                .get()
                .uri(uri)
                .retrieve()
                .body(new ParameterizedTypeReference<List<GeographicCoordinatesDto>>() {});
        if (Objects.isNull(coordinates) || coordinates.isEmpty()) {
            throw new GeographicCoordinatesNotFoundException();
        }
        return coordinates.getFirst();
    }

    private String getUri(final String zipCode) {
        return baseUri + String.format("?q=%s&format=json&polygon_geojson=1&addressdetails=1", zipCode);
    }

}
