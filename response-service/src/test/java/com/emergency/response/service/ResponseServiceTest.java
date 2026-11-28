package com.emergency.response.service;

import com.emergency.response.repository.ResponseRepository;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class ResponseServiceTest {

    @Test
    void updateResponseStatusReturnsNotFoundWhenResponseDoesNotExist() {
        ResponseRepository repository = mock(ResponseRepository.class);
        when(repository.findById(42L)).thenReturn(Optional.empty());

        ResponseService service = new ResponseService(repository);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> service.updateResponseStatus(42L, "COMPLETED")
        );

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
    }
}
