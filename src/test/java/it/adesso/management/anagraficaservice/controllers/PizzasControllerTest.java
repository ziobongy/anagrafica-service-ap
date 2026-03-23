package it.adesso.management.anagraficaservice.controllers;

import it.adesso.management.anagraficaservice.DTOs.PizzaDTO;
import it.adesso.management.anagraficaservice.services.PizzaService;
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
class PizzasControllerTest {

    @Mock
    private PizzaService pizzaService;

    @InjectMocks
    private PizzasController pizzasController;

    @Test
    void findAllReturnsOk() {
        when(pizzaService.findAll()).thenReturn(List.of(PizzaDTO.builder().id(1L).name("Margherita").build()));

        ResponseEntity<List<PizzaDTO>> response = pizzasController.findAll();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().size());
    }

    @Test
    void findByIdReturnsOk() {
        PizzaDTO dto = PizzaDTO.builder().id(2L).name("Diavola").build();
        when(pizzaService.findById(2L)).thenReturn(dto);

        ResponseEntity<PizzaDTO> response = pizzasController.findById(2L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Diavola", response.getBody().getName());
    }

    @Test
    void createReturnsOk() {
        PizzaDTO input = PizzaDTO.builder().name("Capricciosa").build();
        PizzaDTO output = PizzaDTO.builder().id(3L).name("Capricciosa").build();
        when(pizzaService.create(input)).thenReturn(output);

        ResponseEntity<PizzaDTO> response = pizzasController.create(input);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(3L, response.getBody().getId());
    }

    @Test
    void updateReturnsOk() {
        PizzaDTO input = PizzaDTO.builder().name("Quattro Formaggi").build();
        PizzaDTO output = PizzaDTO.builder().id(4L).name("Quattro Formaggi").build();
        when(pizzaService.update(4L, input)).thenReturn(output);

        ResponseEntity<PizzaDTO> response = pizzasController.update(4L, input);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Quattro Formaggi", response.getBody().getName());
    }

    @Test
    void deleteReturnsNoContent() {
        ResponseEntity<Void> response = pizzasController.delete(5L);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(pizzaService).delete(5L);
    }
}

