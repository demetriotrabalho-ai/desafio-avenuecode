package dbrainlab.avenuecode.core.service;

import dbrainlab.avenuecode.core.boundary.GetGeographicCoordinatesFromZipCodeBoundary;
import dbrainlab.avenuecode.core.dto.GeographicCoordinatesDto;
import dbrainlab.avenuecode.core.exception.GeographicCoordinatesNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class GetGeographicCoordinatesFromZipCodeServiceTest {

    @InjectMocks
    GetGeographicCoordinatesFromZipCodeService service;
    @Mock
    GetGeographicCoordinatesFromZipCodeBoundary getGeographicCoordinatesFromZipCodeBoundary;

    @Test
    void test_if_throws_exception_if_coordinates_is_null() {
        final var zipCode = "12345000";
        assertThrows(GeographicCoordinatesNotFoundException.class, () -> service.execute(zipCode));
    }

    @Test
    void test_if_boundary_is_called() {
        final var zipCode = "30160000";
        final var coordinates = new GeographicCoordinatesDto(null, null);
        when(getGeographicCoordinatesFromZipCodeBoundary.execute(zipCode)).thenReturn(coordinates);

        service.execute(zipCode);
        verify(getGeographicCoordinatesFromZipCodeBoundary, times(1)).execute(zipCode);
    }

}
