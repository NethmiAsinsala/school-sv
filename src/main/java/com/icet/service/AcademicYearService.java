package com.icet.service;

import com.icet.dto.AcademicYearDto;

import java.util.List;

public interface AcademicYearService {
    void addYear(AcademicYearDto dto);
    List<AcademicYearDto> getAllYears();
}