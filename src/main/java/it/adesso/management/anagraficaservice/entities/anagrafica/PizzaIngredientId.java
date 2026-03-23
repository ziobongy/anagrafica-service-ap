package it.adesso.management.anagraficaservice.entities.anagrafica;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@EqualsAndHashCode
@Embeddable
public class PizzaIngredientId implements Serializable {
    @Column(name = "ingredient", nullable = false)
    private Long ingredientId;

    @Column(name = "pizza", nullable = false)
    private Long pizzaId;

}