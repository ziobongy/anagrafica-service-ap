package it.adesso.management.anagraficaservice.controllers;

import it.adesso.management.anagraficaservice.DTOs.IngredientDTO;
import it.adesso.management.anagraficaservice.services.IngredientService;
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
class IngredientsControllerTest {

    @Mock
    private IngredientService ingredientService;

    @InjectMocks
    private IngredientsController ingredientsController;

    @Test
    void findAllReturnsOk() {
        when(ingredientService.findAll()).thenReturn(List.of(IngredientDTO.builder().id(1L).name("Pomodoro").build()));

        ResponseEntity<List<IngredientDTO>> response = ingredientsController.findAll();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().size());
    }

    @Test
    void findByIdReturnsOk() {
        IngredientDTO dto = IngredientDTO.builder().id(2L).name("Mozzarella").build();
        when(ingredientService.findById(2L)).thenReturn(dto);

        ResponseEntity<IngredientDTO> response = ingredientsController.findById(2L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Mozzarella", response.getBody().getName());
    }

    @Test
    void createReturnsOk() {
        IngredientDTO input = IngredientDTO.builder().name("Olive").build();
        IngredientDTO output = IngredientDTO.builder().id(3L).name("Olive").build();
        when(ingredientService.create(input)).thenReturn(output);

        ResponseEntity<IngredientDTO> response = ingredientsController.create(input);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(3L, response.getBody().getId());
    }

    @Test
    void updateReturnsOk() {
        IngredientDTO input = IngredientDTO.builder().name("Funghi").build();
        IngredientDTO output = IngredientDTO.builder().id(4L).name("Funghi").build();
        when(ingredientService.update(4L, input)).thenReturn(output);

        ResponseEntity<IngredientDTO> response = ingredientsController.update(4L, input);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Funghi", response.getBody().getName());
    }

    @Test
    void deleteReturnsNoContent() {
        ResponseEntity<Void> response = ingredientsController.delete(5L);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(ingredientService).delete(5L);
    }
}

