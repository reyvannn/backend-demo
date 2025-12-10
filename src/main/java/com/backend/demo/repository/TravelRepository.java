package com.backend.demo.repository;

import com.backend.demo.model.Travel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TravelRepository extends JpaRepository<Travel, Long> {
    List<Travel> findAllByAlamatContainingIgnoreCase(String alamat);
}
