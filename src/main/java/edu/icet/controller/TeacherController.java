package edu.icet.controller;

import edu.icet.dto.StudentDto;
import edu.icet.dto.TeacherDto;
import edu.icet.service.TeacherService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/teacher")
public class TeacherController {

    final TeacherService teacherService;

    @PostMapping("/add")
    public void addTeacher(@RequestBody TeacherDto teacher){
        teacherService.addTeacher(teacher);
    }
    @PutMapping("/update")
    public void updateTeacher(@RequestBody TeacherDto teacherDto){
        teacherService.updateTeacher(teacherDto);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteTeacher(@PathVariable Integer id){
        teacherService.deleteTeacher(id);
    }

    @GetMapping("/get-by-id/{id}")
    public TeacherDto searchTeacherById(@PathVariable Integer id){
        return teacherService.searchTeacherById(id);
    }

    @GetMapping("/get-all")
    public List<TeacherDto> getAll(){
        return teacherService.getAll();
    }

    @GetMapping("/get-all-by-name/{name}")
    public List<TeacherDto> getAllByName(@PathVariable String name){
        return teacherService.searchByName(name);
    }
}
