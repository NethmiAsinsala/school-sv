package com.icet.controller;

import com.icet.dto.SchoolDto;
import com.icet.service.SchoolService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/school")
@CrossOrigin
@RequiredArgsConstructor
public class SchoolController {

    private final SchoolService schoolService;

    @PostMapping("/add")
    public void addSchool(@RequestBody SchoolDto schoolDto) {
        schoolService.addSchool(schoolDto);
    }

    @GetMapping("/get-all")
    public List<SchoolDto> getAll() {
        return schoolService.getAllSchools();
    }
}