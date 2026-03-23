package it.adesso.management.anagraficaservice.services.impl;

import it.adesso.management.anagraficaservice.DTOs.IngredientDTO;
import it.adesso.management.anagraficaservice.DTOs.PizzaDTO;
import it.adesso.management.anagraficaservice.entities.anagrafica.Ingredient;
import it.adesso.management.anagraficaservice.entities.anagrafica.Pizza;
import it.adesso.management.anagraficaservice.entities.anagrafica.PizzaIngredient;
import it.adesso.management.anagraficaservice.entities.anagrafica.PizzaIngredientId;
import it.adesso.management.anagraficaservice.exceptions.NotFoundException;
import it.adesso.management.anagraficaservice.mappers.PizzaMapper;
import it.adesso.management.anagraficaservice.repositories.IngredientRepository;
import it.adesso.management.anagraficaservice.repositories.PizzaRepository;
import it.adesso.management.anagraficaservice.services.PizzaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PizzaServiceImpl implements PizzaService {
    private final PizzaRepository pizzaRepository;
    private final IngredientRepository ingredientRepository;
    private final PizzaMapper pizzaMapper;

    @Override
    public List<PizzaDTO> findAll() {
        return pizzaRepository.findAll().stream()
                .map(pizzaMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public PizzaDTO findById(Long id) {
        Pizza pizza = pizzaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Pizza not found"));
        return pizzaMapper.toDTO(pizza);
    }

    @Override
    public PizzaDTO create(PizzaDTO pizzaDTO) {
        Pizza pizza = pizzaMapper.toEntity(pizzaDTO);
        // Handle ingredients
        if (pizzaDTO.getIngredients() != null) {
            Set<PizzaIngredient> pizzaIngredients = new HashSet<>();
            for (IngredientDTO ingredientDTO : pizzaDTO.getIngredients()) {
                Ingredient ingredient = ingredientRepository.findById(ingredientDTO.getId())
                        .orElseThrow(() -> new NotFoundException("Ingredient not found"));
                PizzaIngredientId id = new PizzaIngredientId();
                id.setPizzaId(pizza.getId());
                id.setIngredientId(ingredient.getId());
                PizzaIngredient pi = new PizzaIngredient();
                pi.setId(id);
                pi.setPizza(pizza);
                pi.setIngredient(ingredient);
                pizzaIngredients.add(pi);
            }
            pizza.setPizzaIngredients(pizzaIngredients);
        }
        pizza = pizzaRepository.save(pizza);
        return pizzaMapper.toDTO(pizza);
    }

    @Override
    public PizzaDTO update(Long id, PizzaDTO pizzaDTO) {
        Pizza pizza = pizzaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Pizza not found"));
        pizza.setName(pizzaDTO.getName());
        // Update base if provided
        if (pizzaDTO.getBase() != null) {
            // Assume base is updated via separate service
        }
        // Handle ingredients - for simplicity, replace all
        if (pizzaDTO.getIngredients() != null) {
            pizza.getPizzaIngredients().clear();
            for (IngredientDTO ingredientDTO : pizzaDTO.getIngredients()) {
                Ingredient ingredient = ingredientRepository.findById(ingredientDTO.getId())
                        .orElseThrow(() -> new NotFoundException("Ingredient not found"));
                PizzaIngredientId piId = new PizzaIngredientId();
                piId.setPizzaId(pizza.getId());
                piId.setIngredientId(ingredient.getId());
                PizzaIngredient pi = new PizzaIngredient();
                pi.setId(piId);
                pi.setPizza(pizza);
                pi.setIngredient(ingredient);
                pizza.getPizzaIngredients().add(pi);
            }
        }
        pizza = pizzaRepository.save(pizza);
        return pizzaMapper.toDTO(pizza);
    }

    @Override
    public void delete(Long id) {
        if (!pizzaRepository.existsById(id)) {
            throw new NotFoundException("Pizza not found");
        }
        pizzaRepository.deleteById(id);
    }
}