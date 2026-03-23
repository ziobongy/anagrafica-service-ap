package it.adesso.management.anagraficaservice.services;

import it.adesso.management.anagraficaservice.DTOs.PizzaDTO;

import java.util.List;

public interface PizzaService {
    List<PizzaDTO> findAll();
    PizzaDTO findById(Long id);
    PizzaDTO create(PizzaDTO pizzaDTO);
    PizzaDTO update(Long id, PizzaDTO pizzaDTO);
    void delete(Long id);
}