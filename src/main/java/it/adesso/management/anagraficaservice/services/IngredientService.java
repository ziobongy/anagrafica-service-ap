package it.adesso.management.anagraficaservice.services;

import it.adesso.management.anagraficaservice.DTOs.IngredientDTO;

import java.util.List;

public interface IngredientService {
    List<IngredientDTO> findAll();
    IngredientDTO findById(Long id);
    IngredientDTO create(IngredientDTO ingredientDTO);
    IngredientDTO update(Long id, IngredientDTO ingredientDTO);
    void delete(Long id);
}