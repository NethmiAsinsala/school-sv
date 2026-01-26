package com.icet.service;

import com.icet.dto.TeacherDto;

import java.util.List;

public interface TeacherService {
    void addTeacher(TeacherDto teacherDto);
    List<TeacherDto> getAllTeachers();
}