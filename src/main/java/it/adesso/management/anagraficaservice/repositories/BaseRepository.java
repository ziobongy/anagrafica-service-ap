package it.adesso.management.anagraficaservice.repositories;

import it.adesso.management.anagraficaservice.entities.anagrafica.Base;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BaseRepository extends JpaRepository<Base, Long> {
}