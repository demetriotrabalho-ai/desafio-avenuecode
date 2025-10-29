package dbrainlab.avenuecode.core.service;

import dbrainlab.avenuecode.core.exception.InvalidZipCodeException;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class ValidateZipCodeService {

    public void execute(final String zipCode) {
        if (Objects.isNull(zipCode) || zipCode.isEmpty()) {
            throw new InvalidZipCodeException();
        }
    }

}
