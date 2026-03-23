package it.adesso.management.anagraficaservice.controllers;

import it.adesso.management.anagraficaservice.DTOs.PizzaDTO;
import it.adesso.management.anagraficaservice.services.PizzaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/pizzas")
public class PizzasController {
    private final PizzaService pizzaService;

    @GetMapping
    public ResponseEntity<List<PizzaDTO>> findAll() {
        return ResponseEntity.ok(pizzaService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PizzaDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(pizzaService.findById(id));
    }

    @PostMapping
    public ResponseEntity<PizzaDTO> create(@RequestBody PizzaDTO pizzaDTO) {
        return ResponseEntity.ok(pizzaService.create(pizzaDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PizzaDTO> update(@PathVariable Long id, @RequestBody PizzaDTO pizzaDTO) {
        return ResponseEntity.ok(pizzaService.update(id, pizzaDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        pizzaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}