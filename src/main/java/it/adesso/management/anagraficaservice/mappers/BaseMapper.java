package it.adesso.management.anagraficaservice.mappers;

import it.adesso.management.anagraficaservice.DTOs.BaseDTO;
import it.adesso.management.anagraficaservice.entities.anagrafica.Base;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BaseMapper {
    BaseDTO toDTO(Base base);
    Base toEntity(BaseDTO baseDTO);
}