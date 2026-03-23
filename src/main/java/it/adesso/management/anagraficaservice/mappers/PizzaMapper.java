package it.adesso.management.anagraficaservice.mappers;

import it.adesso.management.anagraficaservice.DTOs.IngredientDTO;
import it.adesso.management.anagraficaservice.DTOs.PizzaDTO;
import it.adesso.management.anagraficaservice.entities.anagrafica.Ingredient;
import it.adesso.management.anagraficaservice.entities.anagrafica.Pizza;
import it.adesso.management.anagraficaservice.entities.anagrafica.PizzaIngredient;
import lombok.RequiredArgsConstructor;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring", uses = {BaseMapper.class, IngredientMapper.class})
public abstract class PizzaMapper {
    @Autowired
    private IngredientMapper ingredientMapper;

    @Mapping(target = "ingredients", expression = "java(toIngredientDTOs(pizza.getPizzaIngredients()))")
    public abstract PizzaDTO toDTO(Pizza pizza);

    @Mapping(target = "pizzaIngredients", ignore = true)
    public abstract Pizza toEntity(PizzaDTO pizzaDTO);

    protected List<IngredientDTO> toIngredientDTOs(java.util.Set<it.adesso.management.anagraficaservice.entities.anagrafica.PizzaIngredient> pizzaIngredients) {
        if (pizzaIngredients == null) return null;
        return pizzaIngredients.stream()
                .map(PizzaIngredient::getIngredient)
                .map(this.ingredientMapper::toDTO)
                .collect(Collectors.toList());
    }
}