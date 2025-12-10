package com.backend.demo.service.impl;

import com.backend.demo.exception.NotFoundException;
import com.backend.demo.model.Penumpang;
import com.backend.demo.repository.PenumpangRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
class PenumpangServiceImplTest {

    @Mock
    private PenumpangRepository penumpangRepository;

    @InjectMocks
    private PenumpangServiceImpl penumpangService;

    @Test
    void getAllPenumpang() {
        Mockito.when(penumpangRepository.findAll()).thenReturn(List.of(new Penumpang()));
        List<Penumpang> result = penumpangService.getAllPenumpang();
        Assertions.assertEquals(1, result.size());
    }

    @Test
    void getPenumpangById_Success() {
        Penumpang p = new Penumpang();
        p.setIdPenumpang(1L);
        Mockito.when(penumpangRepository.findById(1L)).thenReturn(Optional.of(p));

        Penumpang result = penumpangService.getPenumpangById(1L);
        Assertions.assertEquals(1L, result.getIdPenumpang());
    }

    @Test
    void getPenumpangById_NotFound() {
        Mockito.when(penumpangRepository.findById(1L)).thenReturn(Optional.empty());
        Assertions.assertThrows(NotFoundException.class, () -> penumpangService.getPenumpangById(1L));
    }

    @Test
    void createPenumpang() {
        Penumpang p = new Penumpang();
        Mockito.when(penumpangRepository.save(p)).thenReturn(p);
        Penumpang result = penumpangService.createPenumpang(p);
        Assertions.assertNotNull(result);
    }

    @Test
    void updatePenumpang_Success() {
        Penumpang existing = new Penumpang(1L, "Old", "111");
        Penumpang changes = new Penumpang(null, "New", "222");

        Mockito.when(penumpangRepository.findById(1L)).thenReturn(Optional.of(existing));
        Mockito.when(penumpangRepository.save(Mockito.any(Penumpang.class))).thenAnswer(i -> i.getArguments()[0]);

        Penumpang result = penumpangService.updatePenumpang(1L, changes);
        Assertions.assertEquals("New", result.getNama());
        Assertions.assertEquals("222", result.getNomorTelepon());
    }

    @Test
    void updatePenumpang_NotFound() {
        Penumpang changes = new Penumpang();
        Mockito.when(penumpangRepository.findById(1L)).thenReturn(Optional.empty());
        Assertions.assertThrows(NotFoundException.class, () -> penumpangService.updatePenumpang(1L, changes));
    }

    @Test
    void deletePenumpang_Success() {
        Mockito.when(penumpangRepository.existsById(1L)).thenReturn(true);
        Assertions.assertDoesNotThrow(() -> penumpangService.deletePenumpang(1L));
        Mockito.verify(penumpangRepository).deleteById(1L);
    }

    @Test
    void deletePenumpang_NotFound() {
        Mockito.when(penumpangRepository.existsById(1L)).thenReturn(false);
        Assertions.assertThrows(NotFoundException.class, () -> penumpangService.deletePenumpang(1L));
    }
}