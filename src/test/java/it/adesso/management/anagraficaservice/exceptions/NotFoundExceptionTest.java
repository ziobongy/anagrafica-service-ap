package it.adesso.management.anagraficaservice.exceptions;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NotFoundExceptionTest {

    @Test
    void messageIsPreserved() {
        NotFoundException exception = new NotFoundException("Resource not found");

        assertEquals("Resource not found", exception.getMessage());
    }
}

