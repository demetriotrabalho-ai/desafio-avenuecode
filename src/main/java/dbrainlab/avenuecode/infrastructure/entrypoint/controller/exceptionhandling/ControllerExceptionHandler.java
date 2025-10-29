package dbrainlab.avenuecode.infrastructure.entrypoint.controller.exceptionhandling;

import dbrainlab.avenuecode.core.exception.GeographicCoordinatesNotFoundException;
import dbrainlab.avenuecode.core.exception.InvalidZipCodeException;
import dbrainlab.avenuecode.core.exception.UnableToFindPeakTemperatureException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ControllerExceptionHandler {

    @ExceptionHandler(InvalidZipCodeException.class)
    public ResponseEntity<String> handleInvalidZipCodeException(final InvalidZipCodeException e) {
        return new ResponseEntity<>("The provided zip code is invalid", HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(GeographicCoordinatesNotFoundException.class)
    public ResponseEntity<String> handleGeographicCoordinatesNotFoundException(final GeographicCoordinatesNotFoundException e) {
        return new ResponseEntity<>("Unable to find geographic coordinates for the provided zip code", HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(UnableToFindPeakTemperatureException.class)
    public ResponseEntity<String> handleUnableToFindPeakTemperatureException(final UnableToFindPeakTemperatureException e) {
        return new ResponseEntity<>("Failed to calculate lowest and highest temperature for the day", HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleException(final Exception e) {
        return new ResponseEntity<>("An unexpected error occurred", HttpStatus.INTERNAL_SERVER_ERROR);
    }

}
