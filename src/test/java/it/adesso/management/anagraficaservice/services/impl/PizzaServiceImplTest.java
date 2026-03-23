package it.adesso.management.anagraficaservice.services.impl;

import it.adesso.management.anagraficaservice.DTOs.IngredientDTO;
import it.adesso.management.anagraficaservice.DTOs.PizzaDTO;
import it.adesso.management.anagraficaservice.entities.anagrafica.Ingredient;
import it.adesso.management.anagraficaservice.entities.anagrafica.Pizza;
import it.adesso.management.anagraficaservice.entities.anagrafica.PizzaIngredient;
import it.adesso.management.anagraficaservice.exceptions.NotFoundException;
import it.adesso.management.anagraficaservice.mappers.PizzaMapper;
import it.adesso.management.anagraficaservice.repositories.IngredientRepository;
import it.adesso.management.anagraficaservice.repositories.PizzaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PizzaServiceImplTest {

    @Mock
    private PizzaRepository pizzaRepository;

    @Mock
    private IngredientRepository ingredientRepository;

    @Mock
    private PizzaMapper pizzaMapper;

    @InjectMocks
    private PizzaServiceImpl pizzaService;

    @Test
    void findAllReturnsMappedList() {
        Pizza pizza = Pizza.builder().id(1L).name("Margherita").build();
        PizzaDTO dto = PizzaDTO.builder().id(1L).name("Margherita").build();

        when(pizzaRepository.findAll()).thenReturn(List.of(pizza));
        when(pizzaMapper.toDTO(pizza)).thenReturn(dto);

        List<PizzaDTO> result = pizzaService.findAll();

        assertEquals(1, result.size());
        assertEquals("Margherita", result.getFirst().getName());
    }

    @Test
    void createWithNullIngredientsSkipsIngredientLookup() {
        PizzaDTO input = PizzaDTO.builder().name("Bianca").ingredients(null).build();
        Pizza mapped = Pizza.builder().id(10L).name("Bianca").build();
        Pizza saved = Pizza.builder().id(10L).name("Bianca").build();
        PizzaDTO output = PizzaDTO.builder().id(10L).name("Bianca").build();

        when(pizzaMapper.toEntity(input)).thenReturn(mapped);
        when(pizzaRepository.save(mapped)).thenReturn(saved);
        when(pizzaMapper.toDTO(saved)).thenReturn(output);

        PizzaDTO result = pizzaService.create(input);

        assertEquals(10L, result.getId());
        verifyNoInteractions(ingredientRepository);
    }

    @Test
    void createWithIngredientsBuildsPizzaIngredientSet() {
        IngredientDTO ingredientDTO = IngredientDTO.builder().id(7L).name("Olive").build();
        PizzaDTO input = PizzaDTO.builder().name("Speciale").ingredients(List.of(ingredientDTO)).build();

        Pizza mapped = Pizza.builder().id(11L).name("Speciale").build();
        Ingredient ingredient = Ingredient.builder().id(7L).name("Olive").build();
        Pizza saved = Pizza.builder().id(11L).name("Speciale").pizzaIngredients(mapped.getPizzaIngredients()).build();
        PizzaDTO output = PizzaDTO.builder().id(11L).name("Speciale").build();

        when(pizzaMapper.toEntity(input)).thenReturn(mapped);
        when(ingredientRepository.findById(7L)).thenReturn(Optional.of(ingredient));
        when(pizzaRepository.save(mapped)).thenReturn(saved);
        when(pizzaMapper.toDTO(saved)).thenReturn(output);

        PizzaDTO result = pizzaService.create(input);

        assertEquals(11L, result.getId());
        assertNotNull(mapped.getPizzaIngredients());
        assertEquals(1, mapped.getPizzaIngredients().size());
        PizzaIngredient pi = mapped.getPizzaIngredients().iterator().next();
        assertEquals(11L, pi.getId().getPizzaId());
        assertEquals(7L, pi.getId().getIngredientId());
    }

    @Test
    void createThrowsWhenIngredientNotFound() {
        IngredientDTO ingredientDTO = IngredientDTO.builder().id(99L).build();
        PizzaDTO input = PizzaDTO.builder().name("Error").ingredients(List.of(ingredientDTO)).build();
        Pizza mapped = Pizza.builder().id(20L).name("Error").build();

        when(pizzaMapper.toEntity(input)).thenReturn(mapped);
        when(ingredientRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> pizzaService.create(input));
    }

    @Test
    void updateReplacesIngredientsAndReturnsDto() {
        IngredientDTO ingredientDTO = IngredientDTO.builder().id(8L).name("Funghi").build();
        PizzaDTO update = PizzaDTO.builder().name("Bosco").ingredients(List.of(ingredientDTO)).build();

        Set<PizzaIngredient> existingLinks = new HashSet<>();
        existingLinks.add(new PizzaIngredient());
        Pizza existing = Pizza.builder().id(30L).name("Old").pizzaIngredients(existingLinks).build();

        Ingredient ingredient = Ingredient.builder().id(8L).name("Funghi").build();
        PizzaDTO output = PizzaDTO.builder().id(30L).name("Bosco").build();

        when(pizzaRepository.findById(30L)).thenReturn(Optional.of(existing));
        when(ingredientRepository.findById(8L)).thenReturn(Optional.of(ingredient));
        when(pizzaRepository.save(existing)).thenReturn(existing);
        when(pizzaMapper.toDTO(existing)).thenReturn(output);

        PizzaDTO result = pizzaService.update(30L, update);

        assertEquals("Bosco", existing.getName());
        assertEquals(1, existing.getPizzaIngredients().size());
        assertEquals("Bosco", result.getName());
    }

    @Test
    void updateThrowsWhenPizzaNotFound() {
        when(pizzaRepository.findById(31L)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> pizzaService.update(31L, PizzaDTO.builder().build()));
    }

    @Test
    void deleteCallsRepositoryWhenEntityExists() {
        when(pizzaRepository.existsById(40L)).thenReturn(true);

        pizzaService.delete(40L);

        verify(pizzaRepository).deleteById(40L);
    }

    @Test
    void deleteThrowsWhenEntityMissing() {
        when(pizzaRepository.existsById(41L)).thenReturn(false);

        assertThrows(NotFoundException.class, () -> pizzaService.delete(41L));
        verify(pizzaRepository, never()).deleteById(anyLong());
    }
}

