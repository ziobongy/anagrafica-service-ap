package it.adesso.management.anagraficaservice.controllers;

import it.adesso.management.anagraficaservice.DTOs.BaseDTO;
import it.adesso.management.anagraficaservice.services.BaseService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BasesControllerTest {

    @Mock
    private BaseService baseService;

    @InjectMocks
    private BasesController basesController;

    @Test
    void findAllReturnsOk() {
        when(baseService.findAll()).thenReturn(List.of(BaseDTO.builder().id(1L).name("Classica").build()));

        ResponseEntity<List<BaseDTO>> response = basesController.findAll();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().size());
    }

    @Test
    void findByIdReturnsOk() {
        BaseDTO dto = BaseDTO.builder().id(2L).name("Integrale").build();
        when(baseService.findById(2L)).thenReturn(dto);

        ResponseEntity<BaseDTO> response = basesController.findById(2L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Integrale", response.getBody().getName());
    }

    @Test
    void createReturnsOk() {
        BaseDTO input = BaseDTO.builder().name("Napoli").build();
        BaseDTO output = BaseDTO.builder().id(3L).name("Napoli").build();
        when(baseService.create(input)).thenReturn(output);

        ResponseEntity<BaseDTO> response = basesController.create(input);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(3L, response.getBody().getId());
    }

    @Test
    void updateReturnsOk() {
        BaseDTO input = BaseDTO.builder().name("Romana").build();
        BaseDTO output = BaseDTO.builder().id(4L).name("Romana").build();
        when(baseService.update(4L, input)).thenReturn(output);

        ResponseEntity<BaseDTO> response = basesController.update(4L, input);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Romana", response.getBody().getName());
    }

    @Test
    void deleteReturnsNoContent() {
        ResponseEntity<Void> response = basesController.delete(5L);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(baseService).delete(5L);
    }
}

