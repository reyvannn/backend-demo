package com.backend.demo.service.impl;

import com.backend.demo.exception.NotFoundException;
import com.backend.demo.model.Tiket;
import com.backend.demo.repository.PenumpangRepository;
import com.backend.demo.repository.TiketRepository;
import com.backend.demo.repository.TravelRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
class TiketServiceImplTest {

    @Mock
    private TiketRepository tiketRepository;
    @Mock
    private TravelRepository travelRepository;
    @Mock
    private PenumpangRepository penumpangRepository;

    @InjectMocks
    private TiketServiceImpl tiketService;

    @Test
    void getAllTiket() {
        Mockito.when(tiketRepository.findAll()).thenReturn(List.of(new Tiket()));
        List<Tiket> result = tiketService.getAllTiket();
        Assertions.assertEquals(1, result.size());
    }

    @Test
    void getTiketById_Success() {
        Tiket t = new Tiket();
        t.setId(1L);
        Mockito.when(tiketRepository.findById(1L)).thenReturn(Optional.of(t));
        Tiket result = tiketService.getTiketById(1L);
        Assertions.assertEquals(1L, result.getId());
    }

    @Test
    void getTiketById_NotFound() {
        Mockito.when(tiketRepository.findById(1L)).thenReturn(Optional.empty());
        Assertions.assertThrows(NotFoundException.class, () -> tiketService.getTiketById(1L));
    }

    @Test
    void createTiket_Success() {
        Tiket t = new Tiket();
        t.setIdTravel(10L);
        t.setIdPenumpang(20L);

        Mockito.when(travelRepository.existsById(10L)).thenReturn(true);
        Mockito.when(penumpangRepository.existsById(20L)).thenReturn(true);
        Mockito.when(tiketRepository.save(t)).thenReturn(t);

        Tiket result = tiketService.createTiket(t);
        Assertions.assertNotNull(result);
    }

    @Test
    void createTiket_TravelNotFound() {
        Tiket t = new Tiket();
        t.setIdTravel(10L);
        Mockito.when(travelRepository.existsById(10L)).thenReturn(false);
        Assertions.assertThrows(NotFoundException.class, () -> tiketService.createTiket(t));
    }

    @Test
    void createTiket_PenumpangNotFound() {
        Tiket t = new Tiket();
        t.setIdTravel(10L);
        t.setIdPenumpang(20L);
        Mockito.when(travelRepository.existsById(10L)).thenReturn(true);
        Mockito.when(penumpangRepository.existsById(20L)).thenReturn(false);
        Assertions.assertThrows(NotFoundException.class, () -> tiketService.createTiket(t));
    }

    @Test
    void updateTiket_Success() {
        Tiket existing = new Tiket();
        existing.setId(1L);
        Tiket changes = new Tiket();
        changes.setJadwal(LocalDateTime.now());

        Mockito.when(tiketRepository.findById(1L)).thenReturn(Optional.of(existing));
        Mockito.when(tiketRepository.save(Mockito.any(Tiket.class))).thenAnswer(i -> i.getArguments()[0]);

        Tiket result = tiketService.updateTiket(1L, changes);
        Assertions.assertNotNull(result.getJadwal());
    }

    @Test
    void updateTiket_NotFound() {
        Tiket changes = new Tiket();
        Mockito.when(tiketRepository.findById(1L)).thenReturn(Optional.empty());
        Assertions.assertThrows(NotFoundException.class, () -> tiketService.updateTiket(1L, changes));
    }

    @Test
    void deleteTiket_Success() {
        Mockito.when(tiketRepository.existsById(1L)).thenReturn(true);
        tiketService.deleteTiket(1L);
        Mockito.verify(tiketRepository).deleteById(1L);
    }

    @Test
    void deleteTiket_NotFound() {
        Mockito.when(tiketRepository.existsById(1L)).thenReturn(false);
        Assertions.assertThrows(NotFoundException.class, () -> tiketService.deleteTiket(1L));
    }
}