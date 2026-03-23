package it.adesso.management.anagraficaservice.entities.anagrafica;

import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class EntitiesCoverageTest {

    @Test
    void baseAndIngredientGettersSettersWork() {
        Base base = Base.builder().id(1L).name("Classica").build();
        Ingredient ingredient = Ingredient.builder().id(2L).name("Pomodoro").build();

        base.setName("Integrale");
        ingredient.setName("Mozzarella");

        assertEquals("Integrale", base.getName());
        assertEquals("Mozzarella", ingredient.getName());
    }

    @Test
    void pizzaIngredientIdEqualsAndHashCodeWork() {
        PizzaIngredientId first = new PizzaIngredientId();
        first.setPizzaId(10L);
        first.setIngredientId(20L);

        PizzaIngredientId second = new PizzaIngredientId();
        second.setPizzaId(10L);
        second.setIngredientId(20L);

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void pizzaAndPizzaIngredientRelationsCanBeSet() {
        Base base = Base.builder().id(3L).name("Napoletana").build();
        Ingredient ingredient = Ingredient.builder().id(4L).name("Olive").build();

        Pizza pizza = Pizza.builder().id(30L).name("Speciale").base(base).pizzaIngredients(new HashSet<>()).build();
        PizzaIngredientId linkId = new PizzaIngredientId();
        linkId.setPizzaId(30L);
        linkId.setIngredientId(4L);

        PizzaIngredient link = new PizzaIngredient();
        link.setId(linkId);
        link.setPizza(pizza);
        link.setIngredient(ingredient);

        Set<PizzaIngredient> links = new HashSet<>();
        links.add(link);
        pizza.setPizzaIngredients(links);

        assertEquals("Speciale", pizza.getName());
        assertEquals("Napoletana", pizza.getBase().getName());
        assertEquals(1, pizza.getPizzaIngredients().size());
        assertEquals(4L, pizza.getPizzaIngredients().iterator().next().getId().getIngredientId());
    }
}

