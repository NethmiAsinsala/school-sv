package com.icet.service.impl;

import com.icet.dto.StudentParentDto;
import com.icet.entity.ParentEntity;
import com.icet.entity.StudentEntity;
import com.icet.entity.StudentParentEntity;
import com.icet.entity.key.StudentParentKey;
import com.icet.repository.ParentRepository;
import com.icet.repository.StudentParentRepository;
import com.icet.repository.StudentRepository;
import com.icet.service.RelationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RelationServiceImpl implements RelationService {

    private final StudentParentRepository relationRepository;
    private final StudentRepository studentRepository;
    private final ParentRepository parentRepository;

    @Override
    public void addStudentParentRelation(StudentParentDto dto) {
        StudentParentKey key = new StudentParentKey();
        key.setStudentId(dto.getStudentId());
        key.setParentId(dto.getParentId());

        StudentParentEntity entity = new StudentParentEntity();
        entity.setId(key);
        entity.setRelationship(dto.getRelationship());
        entity.setIsEmergencyContact(dto.getIsEmergencyContact());

        StudentEntity student = studentRepository.findById(dto.getStudentId()).orElse(null);
        ParentEntity parent = parentRepository.findById(dto.getParentId()).orElse(null);

        if (student != null && parent != null) {
            entity.setStudent(student);
            entity.setParent(parent);

            relationRepository.save(entity);
        }
    }
}