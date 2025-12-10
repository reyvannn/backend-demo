package com.backend.demo.service;

import com.backend.demo.model.Tiket;
import java.util.List;

public interface TiketService {
    List<Tiket> getAllTiket();
    Tiket getTiketById(Long id);
    Tiket createTiket(Tiket tiket);
    Tiket updateTiket(Long id, Tiket tiket);
    void deleteTiket(Long id);
}