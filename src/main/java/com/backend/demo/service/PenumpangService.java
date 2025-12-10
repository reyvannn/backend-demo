package com.backend.demo.service;

import com.backend.demo.model.Penumpang;
import java.util.List;

public interface PenumpangService {
    List<Penumpang> getAllPenumpang();
    Penumpang getPenumpangById(Long id);
    Penumpang createPenumpang(Penumpang penumpang);
    Penumpang updatePenumpang(Long id, Penumpang penumpang);
    void deletePenumpang(Long id);
}