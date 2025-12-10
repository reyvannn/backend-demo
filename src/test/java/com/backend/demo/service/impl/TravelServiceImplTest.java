package com.backend.demo.service.impl;

import com.backend.demo.exception.NotFoundException;
import com.backend.demo.model.Travel;
import com.backend.demo.repository.TravelRepository;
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
class TravelServiceImplTest {

    @Mock
    private TravelRepository travelRepository;

    @InjectMocks
    private TravelServiceImpl travelService;

    @Test
    void getAllTravel() {
        Mockito.when(travelRepository.findAll()).thenReturn(List.of(new Travel()));
        List<Travel> result = travelService.getAllTravel();
        Assertions.assertFalse(result.isEmpty());
    }

    @Test
    void getAllTravelByAlamat() {
        Mockito.when(travelRepository.findAllByAlamatContainingIgnoreCase("Jakarta")).thenReturn(List.of(new Travel()));
        List<Travel> result = travelService.getAllTravelByAlamat("Jakarta");
        Assertions.assertFalse(result.isEmpty());
    }

    @Test
    void getTravelById_Success() {
        Travel t = new Travel();
        t.setId(1L);
        Mockito.when(travelRepository.findById(1L)).thenReturn(Optional.of(t));
        Travel result = travelService.getTravelById(1L);
        Assertions.assertEquals(1L, result.getId());
    }

    @Test
    void getTravelById_NotFound() {
        Mockito.when(travelRepository.findById(1L)).thenReturn(Optional.empty());
        Assertions.assertThrows(NotFoundException.class, () -> travelService.getTravelById(1L));
    }

    @Test
    void createTravel() {
        Travel t = new Travel();
        Mockito.when(travelRepository.save(t)).thenReturn(t);
        Travel result = travelService.createTravel(t);
        Assertions.assertNotNull(result);
    }

    @Test
    void updateTravel_Success() {
        Travel existing = new Travel();
        existing.setId(1L);
        Travel changes = new Travel();
        changes.setNamaTravel("Updated");
        changes.setAlamat("New Addr");

        Mockito.when(travelRepository.findById(1L)).thenReturn(Optional.of(existing));
        Mockito.when(travelRepository.save(Mockito.any(Travel.class))).thenAnswer(i -> i.getArguments()[0]);

        Travel result = travelService.updateTravel(1L, changes);
        Assertions.assertEquals("Updated", result.getNamaTravel());
        Assertions.assertEquals("New Addr", result.getAlamat());
    }

    @Test
    void updateTravel_NotFound() {
        Travel changes = new Travel();
        Mockito.when(travelRepository.findById(1L)).thenReturn(Optional.empty());
        Assertions.assertThrows(NotFoundException.class, () -> travelService.updateTravel(1L, changes));
    }

    @Test
    void deleteTravel_Success() {
        Mockito.when(travelRepository.existsById(1L)).thenReturn(true);
        travelService.deleteTravel(1L);
        Mockito.verify(travelRepository).deleteById(1L);
    }

    @Test
    void deleteTravel_NotFound() {
        Mockito.when(travelRepository.existsById(1L)).thenReturn(false);
        Assertions.assertThrows(NotFoundException.class, () -> travelService.deleteTravel(1L));
    }
}