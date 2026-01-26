package com.icet.service;

import com.icet.dto.SchoolDto;

import java.util.List;

public interface SchoolService {
    void addSchool(SchoolDto schoolDto);
    List<SchoolDto> getAllSchools();
}