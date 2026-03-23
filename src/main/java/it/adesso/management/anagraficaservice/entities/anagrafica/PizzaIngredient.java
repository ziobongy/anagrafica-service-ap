package it.adesso.management.anagraficaservice.entities.anagrafica;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "pizza_ingredients")
public class PizzaIngredient {
    @EmbeddedId
    private PizzaIngredientId id;

    @MapsId("ingredientId")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ingredient", nullable = false)
    private Ingredient ingredient;

    @MapsId("pizzaId")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "pizza", nullable = false)
    private Pizza pizza;

}