package com.backend.demo.service.impl;

import com.backend.demo.exception.NotFoundException;
import com.backend.demo.model.Travel;
import com.backend.demo.repository.TravelRepository;
import com.backend.demo.service.TravelService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
public class TravelServiceImpl implements TravelService {
    private static final String NOT_FOUND_TRAVEL_ERROR = "Travel dengan id %s tidak ditemukan";

    private final TravelRepository travelRepository;

    public TravelServiceImpl(TravelRepository travelRepository) {
        this.travelRepository = travelRepository;
    }

    @Override
    @Transactional
    @Cacheable(value = "travels_all")
    public List<Travel> getAllTravel() {
        log.info(">>> ⚠️ ACCESSING DATABASE for GET TRAVELS");
        return travelRepository.findAll();
    }

    @Override
    @Transactional
    @Cacheable(
            value = "travels_by_alamat",
            key = "#alamat == null ? 'null' : #alamat.toLowerCase()"
    )
    public List<Travel> getAllTravelByAlamat(String alamat) {
        return travelRepository.findAllByAlamatContainingIgnoreCase(alamat);
    }

    @Override
    @Transactional
    @Cacheable(value = "travel_by_id", key = "#id")
    public Travel getTravelById(Long id) {
        return travelRepository.findById(id).orElseThrow(() -> new NotFoundException(String.format(NOT_FOUND_TRAVEL_ERROR, id)));
    }

    @Override
    @Transactional
    @Caching(evict = {
            // list caches are now stale
            @CacheEvict(value = "travels_all", allEntries = true),
            @CacheEvict(value = "travels_by_alamat", allEntries = true)
            // no need to evict travel_by_id; first read will populate
    })
    public Travel createTravel(Travel travel) {
        Travel created = travelRepository.save(travel);
        log.info("Travel dengan id {} berhasil dibuat", created.getId());
        return created;
    }

    @Override
    @Transactional
    @Caching(evict = {
            @CacheEvict(value = "travel_by_id", key = "#id"),
            @CacheEvict(value = "travels_all", allEntries = true),
            @CacheEvict(value = "travels_by_alamat", allEntries = true)
    })
    public Travel updateTravel(Long id, Travel changes) {
        Travel existing = travelRepository.findById(id).orElseThrow(() -> new NotFoundException(String.format(NOT_FOUND_TRAVEL_ERROR, id)));
        existing.setNamaTravel(changes.getNamaTravel());
        existing.setNomorTelepon(changes.getNomorTelepon());
        existing.setAlamat(changes.getAlamat());
        existing.setNomorPolisi(changes.getNomorPolisi());
        existing.setJenisBus(changes.getJenisBus());

        Travel updated = travelRepository.save(existing);
        log.info("Travel dengan id {} berhasil diperbarui", updated.getId());
        return travelRepository.save(updated);
    }

    @Override
    @Transactional
    @Caching(evict = {
            @CacheEvict(value = "travel_by_id", key = "#id"),
            @CacheEvict(value = "travels_all", allEntries = true),
            @CacheEvict(value = "travels_by_alamat", allEntries = true)
    })
    public void deleteTravel(Long id) {
        if (!travelRepository.existsById(id)) {
            log.debug("Travel dengan id {} tidak ditemukan", id);
            throw new NotFoundException(String.format(NOT_FOUND_TRAVEL_ERROR, id));
        }
        log.info("Travel dengan id {} berhasil dihapus", id);
        travelRepository.deleteById(id);
    }
}
