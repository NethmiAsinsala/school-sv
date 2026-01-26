package com.icet.repository;
import com.icet.entity.ClubEntity;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ClubRepository extends JpaRepository<ClubEntity, Integer> {}