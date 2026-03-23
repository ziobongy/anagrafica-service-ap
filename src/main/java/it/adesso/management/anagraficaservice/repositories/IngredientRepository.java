package it.adesso.management.anagraficaservice.repositories;

import it.adesso.management.anagraficaservice.entities.anagrafica.Ingredient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IngredientRepository extends JpaRepository<Ingredient, Long> {
}