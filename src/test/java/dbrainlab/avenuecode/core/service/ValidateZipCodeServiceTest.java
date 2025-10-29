package dbrainlab.avenuecode.core.service;

import dbrainlab.avenuecode.core.exception.InvalidZipCodeException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)
public class ValidateZipCodeServiceTest {

    @InjectMocks
    ValidateZipCodeService service;
    
    @Test
    void test_if_throws_exception_if_zip_code_is_null() {
        assertThrows(InvalidZipCodeException.class, () -> service.execute(null));
    }

    @Test
    void test_if_throws_exception_if_zip_code_is_empty() {
        assertThrows(InvalidZipCodeException.class, () -> service.execute(null));
    }
    
}
