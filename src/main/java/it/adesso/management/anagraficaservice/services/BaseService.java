package it.adesso.management.anagraficaservice.services;

import it.adesso.management.anagraficaservice.DTOs.BaseDTO;

import java.util.List;

public interface BaseService {
    List<BaseDTO> findAll();
    BaseDTO findById(Long id);
    BaseDTO create(BaseDTO baseDTO);
    BaseDTO update(Long id, BaseDTO baseDTO);
    void delete(Long id);
}