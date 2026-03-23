package it.adesso.management.anagraficaservice.DTOs;

import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class IngredientDTO {
    private Long id;
    private String name;
}