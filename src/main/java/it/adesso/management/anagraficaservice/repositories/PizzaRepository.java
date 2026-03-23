package it.adesso.management.anagraficaservice.repositories;

import it.adesso.management.anagraficaservice.entities.anagrafica.Pizza;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PizzaRepository extends JpaRepository<Pizza, Long> {
}