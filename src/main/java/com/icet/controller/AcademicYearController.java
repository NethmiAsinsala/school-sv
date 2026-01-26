package com.icet.controller;

import com.icet.dto.AcademicYearDto;
import com.icet.service.AcademicYearService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/academic-year")
@CrossOrigin
@RequiredArgsConstructor
public class AcademicYearController {
    private final AcademicYearService academicYearServiceervice;

    @PostMapping("/add")
    public void addYear(@RequestBody AcademicYearDto dto) {
        academicYearServiceervice.addYear(dto);
    }

    @GetMapping("/get-all")
    public List<AcademicYearDto> getAll() {
        return academicYearServiceervice.getAllYears();
    }
}