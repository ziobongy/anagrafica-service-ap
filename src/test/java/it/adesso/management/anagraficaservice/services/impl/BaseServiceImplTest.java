package it.adesso.management.anagraficaservice.services.impl;

import it.adesso.management.anagraficaservice.DTOs.BaseDTO;
import it.adesso.management.anagraficaservice.entities.anagrafica.Base;
import it.adesso.management.anagraficaservice.exceptions.NotFoundException;
import it.adesso.management.anagraficaservice.mappers.BaseMapper;
import it.adesso.management.anagraficaservice.repositories.BaseRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BaseServiceImplTest {

    @Mock
    private BaseRepository baseRepository;

    @Mock
    private BaseMapper baseMapper;

    @InjectMocks
    private BaseServiceImpl baseService;

    @Test
    void findAllReturnsMappedList() {
        Base base = Base.builder().id(1L).name("Classica").build();
        BaseDTO dto = BaseDTO.builder().id(1L).name("Classica").build();

        when(baseRepository.findAll()).thenReturn(List.of(base));
        when(baseMapper.toDTO(base)).thenReturn(dto);

        List<BaseDTO> result = baseService.findAll();

        assertEquals(1, result.size());
        assertEquals("Classica", result.getFirst().getName());
    }

    @Test
    void findByIdThrowsWhenNotFound() {
        when(baseRepository.findById(99L)).thenReturn(Optional.empty());

        NotFoundException ex = assertThrows(NotFoundException.class, () -> baseService.findById(99L));

        assertEquals("Base not found", ex.getMessage());
    }

    @Test
    void createSavesAndReturnsDto() {
        BaseDTO input = BaseDTO.builder().name("Integrale").build();
        Base entity = Base.builder().name("Integrale").build();
        Base saved = Base.builder().id(2L).name("Integrale").build();
        BaseDTO output = BaseDTO.builder().id(2L).name("Integrale").build();

        when(baseMapper.toEntity(input)).thenReturn(entity);
        when(baseRepository.save(entity)).thenReturn(saved);
        when(baseMapper.toDTO(saved)).thenReturn(output);

        BaseDTO result = baseService.create(input);

        assertEquals(2L, result.getId());
        verify(baseRepository).save(entity);
    }

    @Test
    void updateChangesNameAndReturnsDto() {
        BaseDTO update = BaseDTO.builder().name("Napoli").build();
        Base existing = Base.builder().id(3L).name("Vecchia").build();
        BaseDTO mapped = BaseDTO.builder().id(3L).name("Napoli").build();

        when(baseRepository.findById(3L)).thenReturn(Optional.of(existing));
        when(baseRepository.save(existing)).thenReturn(existing);
        when(baseMapper.toDTO(existing)).thenReturn(mapped);

        BaseDTO result = baseService.update(3L, update);

        assertEquals("Napoli", existing.getName());
        assertEquals("Napoli", result.getName());
    }

    @Test
    void deleteCallsRepositoryWhenEntityExists() {
        when(baseRepository.existsById(4L)).thenReturn(true);

        baseService.delete(4L);

        verify(baseRepository).deleteById(4L);
    }

    @Test
    void deleteThrowsWhenEntityMissing() {
        when(baseRepository.existsById(5L)).thenReturn(false);

        assertThrows(NotFoundException.class, () -> baseService.delete(5L));
        verify(baseRepository, never()).deleteById(anyLong());
    }
}

