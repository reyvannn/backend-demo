package com.backend.demo.repository;

import com.backend.demo.model.Penumpang;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PenumpangRepository extends JpaRepository<Penumpang, Long> {
}
