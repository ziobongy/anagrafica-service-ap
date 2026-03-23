package it.adesso.management.anagraficaservice.services.impl;

import it.adesso.management.anagraficaservice.DTOs.BaseDTO;
import it.adesso.management.anagraficaservice.entities.anagrafica.Base;
import it.adesso.management.anagraficaservice.exceptions.NotFoundException;
import it.adesso.management.anagraficaservice.mappers.BaseMapper;
import it.adesso.management.anagraficaservice.repositories.BaseRepository;
import it.adesso.management.anagraficaservice.services.BaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BaseServiceImpl implements BaseService {
    private final BaseRepository baseRepository;
    private final BaseMapper baseMapper;

    @Override
    public List<BaseDTO> findAll() {
        return baseRepository.findAll().stream()
                .map(baseMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public BaseDTO findById(Long id) {
        Base base = baseRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Base not found"));
        return baseMapper.toDTO(base);
    }

    @Override
    public BaseDTO create(BaseDTO baseDTO) {
        Base base = baseMapper.toEntity(baseDTO);
        base = baseRepository.save(base);
        return baseMapper.toDTO(base);
    }

    @Override
    public BaseDTO update(Long id, BaseDTO baseDTO) {
        Base base = baseRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Base not found"));
        base.setName(baseDTO.getName());
        base = baseRepository.save(base);
        return baseMapper.toDTO(base);
    }

    @Override
    public void delete(Long id) {
        if (!baseRepository.existsById(id)) {
            throw new NotFoundException("Base not found");
        }
        baseRepository.deleteById(id);
    }
}