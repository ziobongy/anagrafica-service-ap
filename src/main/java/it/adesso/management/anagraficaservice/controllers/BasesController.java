package it.adesso.management.anagraficaservice.controllers;

import it.adesso.management.anagraficaservice.DTOs.BaseDTO;
import it.adesso.management.anagraficaservice.services.BaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/bases")
public class BasesController {
    private final BaseService baseService;

    @GetMapping
    public ResponseEntity<List<BaseDTO>> findAll() {
        return ResponseEntity.ok(baseService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BaseDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(baseService.findById(id));
    }

    @PostMapping
    public ResponseEntity<BaseDTO> create(@RequestBody BaseDTO baseDTO) {
        return ResponseEntity.ok(baseService.create(baseDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BaseDTO> update(@PathVariable Long id, @RequestBody BaseDTO baseDTO) {
        return ResponseEntity.ok(baseService.update(id, baseDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        baseService.delete(id);
        return ResponseEntity.noContent().build();
    }
}