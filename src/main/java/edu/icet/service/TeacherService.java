package edu.icet.service;

import edu.icet.dto.StudentDto;
import edu.icet.dto.TeacherDto;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public interface TeacherService {
    void addTeacher(TeacherDto teacherDto);
    void updateTeacher(TeacherDto teacherDto);
    void deleteTeacher(Integer id);
    TeacherDto searchTeacherById(Integer id);
    List<TeacherDto> getAll();
    List<TeacherDto> searchByName(String name);
}
