package it.adesso.management.anagraficaservice.DTOs;

import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class BaseDTO {
    private Long id;
    private String name;
}