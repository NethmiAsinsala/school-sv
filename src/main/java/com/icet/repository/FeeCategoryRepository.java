package com.icet.repository;
import com.icet.entity.FeeCategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FeeCategoryRepository extends JpaRepository<FeeCategoryEntity, Integer> {}