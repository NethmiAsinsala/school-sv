package com.icet.controller;

import com.icet.dto.StudentParentDto;
import com.icet.service.RelationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/relation")
@CrossOrigin
@RequiredArgsConstructor
public class RelationController {
    private final RelationService relationService;

    @PostMapping("/link-student-parent")
    public void linkStudentParent(@RequestBody StudentParentDto dto) {
        relationService.addStudentParentRelation(dto);
    }
}