package com.backend.demo.service.impl;

import com.backend.demo.exception.NotFoundException;
import com.backend.demo.model.Penumpang;
import com.backend.demo.repository.PenumpangRepository;
import com.backend.demo.service.PenumpangService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
public class PenumpangServiceImpl implements PenumpangService {
    public static final String NOT_FOUND_PENUMPANG_ERROR = "Penumpang dengan id %s tidak ditemukan";

    private final PenumpangRepository penumpangRepository;

    public PenumpangServiceImpl(PenumpangRepository penumpangRepository) {
        this.penumpangRepository = penumpangRepository;
    }

    @Override
    @Transactional
    @Cacheable("penumpangs_all")
    public List<Penumpang> getAllPenumpang() {
        return penumpangRepository.findAll();
    }

    @Override
    @Transactional
    @Cacheable(value = "penumpang_by_id", key = "#id")
    public Penumpang getPenumpangById(Long id) {
        return penumpangRepository.findById(id).orElseThrow(() -> new NotFoundException(String.format(NOT_FOUND_PENUMPANG_ERROR, id)));
    }

    @Override
    @Transactional
    @CacheEvict(value = "penumpangs_all", allEntries = true)
    public Penumpang createPenumpang(Penumpang penumpang) {
        Penumpang created = penumpangRepository.save(penumpang);
        log.info("Penumpang dengan id {} berhasil dibuat", created.getIdPenumpang());
        return created;
    }

    @Override
    @Transactional
    @Caching(evict = {
            @CacheEvict(value = "penumpang_by_id", key = "#id"),
            @CacheEvict(value = "penumpangs_all", allEntries = true)
    })
    public Penumpang updatePenumpang(Long id, Penumpang changes) {
        Penumpang existing = penumpangRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(String.format(NOT_FOUND_PENUMPANG_ERROR, id)));
        existing.setNama(changes.getNama());
        existing.setNomorTelepon(changes.getNomorTelepon());

        Penumpang updated = penumpangRepository.save(existing);
        log.info("Penumpang dengan id {} berhasil diperbarui", id);
        return updated;
    }

    @Override
    @Transactional
    @Caching(evict = {
            @CacheEvict(value = "penumpang_by_id", key = "#id"),
            @CacheEvict(value = "penumpangs_all", allEntries = true)
    })
    public void deletePenumpang(Long id) {
        if (!penumpangRepository.existsById(id)) {
            log.debug("Penumpang dengan id {} tidak ditemukan", id);
            throw new NotFoundException(String.format(NOT_FOUND_PENUMPANG_ERROR, id));
        }
        penumpangRepository.deleteById(id);
        log.info("Penumpang dengan id {} berhasil dihapus", id);
    }
}
