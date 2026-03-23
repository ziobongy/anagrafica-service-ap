package it.adesso.management.anagraficaservice.services.impl;

import it.adesso.management.anagraficaservice.DTOs.IngredientDTO;
import it.adesso.management.anagraficaservice.entities.anagrafica.Ingredient;
import it.adesso.management.anagraficaservice.exceptions.NotFoundException;
import it.adesso.management.anagraficaservice.mappers.IngredientMapper;
import it.adesso.management.anagraficaservice.repositories.IngredientRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class IngredientServiceImplTest {

    @Mock
    private IngredientRepository ingredientRepository;

    @Mock
    private IngredientMapper ingredientMapper;

    @InjectMocks
    private IngredientServiceImpl ingredientService;

    @Test
    void findAllReturnsMappedList() {
        Ingredient ingredient = Ingredient.builder().id(1L).name("Pomodoro").build();
        IngredientDTO dto = IngredientDTO.builder().id(1L).name("Pomodoro").build();

        when(ingredientRepository.findAll()).thenReturn(List.of(ingredient));
        when(ingredientMapper.toDTO(ingredient)).thenReturn(dto);

        List<IngredientDTO> result = ingredientService.findAll();

        assertEquals(1, result.size());
        assertEquals("Pomodoro", result.getFirst().getName());
    }

    @Test
    void findByIdThrowsWhenNotFound() {
        when(ingredientRepository.findById(99L)).thenReturn(Optional.empty());

        NotFoundException ex = assertThrows(NotFoundException.class, () -> ingredientService.findById(99L));

        assertEquals("Ingredient not found", ex.getMessage());
    }

    @Test
    void createSavesAndReturnsDto() {
        IngredientDTO input = IngredientDTO.builder().name("Mozzarella").build();
        Ingredient entity = Ingredient.builder().name("Mozzarella").build();
        Ingredient saved = Ingredient.builder().id(2L).name("Mozzarella").build();
        IngredientDTO output = IngredientDTO.builder().id(2L).name("Mozzarella").build();

        when(ingredientMapper.toEntity(input)).thenReturn(entity);
        when(ingredientRepository.save(entity)).thenReturn(saved);
        when(ingredientMapper.toDTO(saved)).thenReturn(output);

        IngredientDTO result = ingredientService.create(input);

        assertEquals(2L, result.getId());
        verify(ingredientRepository).save(entity);
    }

    @Test
    void updateChangesNameAndReturnsDto() {
        IngredientDTO update = IngredientDTO.builder().name("Basilico").build();
        Ingredient existing = Ingredient.builder().id(3L).name("Vecchio").build();
        IngredientDTO mapped = IngredientDTO.builder().id(3L).name("Basilico").build();

        when(ingredientRepository.findById(3L)).thenReturn(Optional.of(existing));
        when(ingredientRepository.save(existing)).thenReturn(existing);
        when(ingredientMapper.toDTO(existing)).thenReturn(mapped);

        IngredientDTO result = ingredientService.update(3L, update);

        assertEquals("Basilico", existing.getName());
        assertEquals("Basilico", result.getName());
    }

    @Test
    void deleteCallsRepositoryWhenEntityExists() {
        when(ingredientRepository.existsById(4L)).thenReturn(true);

        ingredientService.delete(4L);

        verify(ingredientRepository).deleteById(4L);
    }

    @Test
    void deleteThrowsWhenEntityMissing() {
        when(ingredientRepository.existsById(5L)).thenReturn(false);

        assertThrows(NotFoundException.class, () -> ingredientService.delete(5L));
        verify(ingredientRepository, never()).deleteById(anyLong());
    }
}

