package it.adesso.management.anagraficaservice.DTOs;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DtoCoverageTest {

    @Test
    void baseDtoBuilderAndSettersWork() {
        BaseDTO dto = BaseDTO.builder().id(1L).name("Classica").build();
        dto.setName("Integrale");

        assertEquals(1L, dto.getId());
        assertEquals("Integrale", dto.getName());
    }

    @Test
    void ingredientDtoBuilderAndSettersWork() {
        IngredientDTO dto = IngredientDTO.builder().id(2L).name("Pomodoro").build();
        dto.setName("Mozzarella");

        assertEquals(2L, dto.getId());
        assertEquals("Mozzarella", dto.getName());
    }

    @Test
    void pizzaDtoBuilderAndSettersWork() {
        BaseDTO base = BaseDTO.builder().id(3L).name("Napoletana").build();
        IngredientDTO ingredient = IngredientDTO.builder().id(4L).name("Basilico").build();

        PizzaDTO dto = PizzaDTO.builder()
                .id(5L)
                .name("Marinara")
                .base(base)
                .ingredients(List.of(ingredient))
                .build();

        dto.setName("Margherita");

        assertEquals(5L, dto.getId());
        assertEquals("Margherita", dto.getName());
        assertEquals("Napoletana", dto.getBase().getName());
        assertEquals(1, dto.getIngredients().size());
    }
}

