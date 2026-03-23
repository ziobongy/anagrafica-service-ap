package it.adesso.management.anagraficaservice.mappers;

import it.adesso.management.anagraficaservice.DTOs.IngredientDTO;
import it.adesso.management.anagraficaservice.entities.anagrafica.Ingredient;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface IngredientMapper {
    IngredientDTO toDTO(Ingredient ingredient);
    Ingredient toEntity(IngredientDTO ingredientDTO);
}