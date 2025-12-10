package com.backend.demo.service.impl;

import com.backend.demo.exception.NotFoundException;
import com.backend.demo.model.Tiket;
import com.backend.demo.repository.PenumpangRepository;
import com.backend.demo.repository.TiketRepository;
import com.backend.demo.repository.TravelRepository;
import com.backend.demo.service.TiketService;
import lombok.RequiredArgsConstructor;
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
@RequiredArgsConstructor
public class TiketServiceImpl implements TiketService {
    private static final String NOT_FOUND_TIKET_ERROR = "Tiket dengan id %s tidak ditemukan";

    private final TiketRepository tiketRepository;
    private final TravelRepository travelRepository;
    private final PenumpangRepository penumpangRepository;

    @Override
    @Transactional
    @Cacheable("tikets_all")
    public List<Tiket> getAllTiket() {
        return tiketRepository.findAll();
    }

    @Override
    @Transactional
    @Cacheable(value = "tiket_by_id", key = "#id")
    public Tiket getTiketById(Long id) {
        return tiketRepository.findById(id).orElseThrow(() -> new NotFoundException(String.format(NOT_FOUND_TIKET_ERROR, id)));
    }

    @Override
    @Transactional
    @CacheEvict(value = "tikets_all", allEntries = true)
    public Tiket createTiket(Tiket tiket) {
        if (!travelRepository.existsById(tiket.getIdTravel()) || !penumpangRepository.existsById(tiket.getIdPenumpang())) {
            log.debug("Travel atau Penumpang dengan id {} tidak ditemukan", tiket.getIdTravel());
            throw new NotFoundException("Travel atau Penumpang tidak ditemukan");
        }
        return tiketRepository.save(tiket);
    }

    @Override
    @Transactional
    @Caching(evict = {
            @CacheEvict(value = "tiket_by_id", key = "#id"),
            @CacheEvict(value = "tikets_all", allEntries = true)
    })
    public Tiket updateTiket(Long id, Tiket changes) {
        Tiket existing = tiketRepository.findById(id).orElseThrow(() -> new NotFoundException(String.format(NOT_FOUND_TIKET_ERROR, id)));
        existing.setJadwal(changes.getJadwal());

        Tiket updated = tiketRepository.save(existing);
        log.info("Tiket dengan id {} berhasil diperbarui", updated.getId());
        return updated;
    }

    @Override
    @Transactional
    @Caching(evict = {
            @CacheEvict(value = "tiket_by_id", key = "#id"),
            @CacheEvict(value = "tikets_all", allEntries = true)
    })
    public void deleteTiket(Long id) {
        if (!tiketRepository.existsById(id)) {
            log.debug(String.format(NOT_FOUND_TIKET_ERROR, id));
            throw new NotFoundException(String.format(NOT_FOUND_TIKET_ERROR, id));
        }
        log.info("Tiket dengan id {} berhasil dihapus", id);
        tiketRepository.deleteById(id);
    }
}
