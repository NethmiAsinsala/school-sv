package com.icet.repository;

import com.icet.entity.StudentParentEntity;
import com.icet.entity.key.StudentParentKey;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentParentRepository extends JpaRepository<StudentParentEntity, StudentParentKey> {
}