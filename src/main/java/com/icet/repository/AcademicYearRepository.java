package com.icet.repository;

import com.icet.entity.AcademicYearEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface AcademicYearRepository extends JpaRepository<AcademicYearEntity, Integer> {
    Optional<AcademicYearEntity> findByIsActiveTrue();
}