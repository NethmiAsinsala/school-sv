package edu.icet.service.impl;

import edu.icet.dto.StudentDto;
import edu.icet.dto.TeacherDto;
import edu.icet.entity.TeacherEntity;
import edu.icet.repository.TeacherRepository;
import edu.icet.service.TeacherService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TeacherServiceImpl implements TeacherService {

    final TeacherRepository repository;

    @Override
    public void addTeacher(TeacherDto teacherDto) {
        TeacherEntity teacherEntity = new TeacherEntity();

        teacherEntity.setId(teacherDto.getId());
        teacherEntity.setName(teacherDto.getName());
        teacherEntity.setAddress(teacherDto.getAddress());
        teacherEntity.setNic(teacherDto.getNic());
        teacherEntity.setDepartment(teacherDto.getDepartment());
        teacherEntity.setGender(teacherDto.getGender());
        teacherEntity.setSchoolId(teacherDto.getSchoolId());
        teacherEntity.setPhone(teacherDto.getPhone());

        repository.save(teacherEntity);

    }

    @Override
    public void updateTeacher(TeacherDto teacherDto) {
        TeacherEntity teacherEntity = new TeacherEntity();

        teacherEntity.setId(teacherDto.getId());
        teacherEntity.setName(teacherDto.getName());
        teacherEntity.setAddress(teacherDto.getAddress());
        teacherEntity.setNic(teacherDto.getNic());
        teacherEntity.setDepartment(teacherDto.getDepartment());
        teacherEntity.setGender(teacherDto.getGender());
        teacherEntity.setSchoolId(teacherDto.getSchoolId());
        teacherEntity.setPhone(teacherDto.getPhone());

        repository.save(teacherEntity);
    }

    @Override
    public void deleteTeacher(Integer id) {
        repository.deleteById(id);
    }


    @Override
    public TeacherDto searchTeacherById(Integer id) {

        TeacherDto teacherDto = new TeacherDto();
        TeacherEntity teacherEntity = repository.findById(id).get();

        teacherDto.setId(teacherEntity.getId());
        teacherDto.setName(teacherEntity.getName());
        teacherDto.setAddress(teacherEntity.getAddress());
        teacherDto.setNic(teacherEntity.getNic());
        teacherDto.setDepartment(teacherEntity.getDepartment());
        teacherDto.setGender(teacherEntity.getGender());
        teacherDto.setSchoolId(teacherEntity.getSchoolId());
        teacherDto.setPhone(teacherEntity.getPhone());

        return teacherDto;



    }

    @Override
    public List<TeacherDto> getAll() {
        List<TeacherEntity> all = repository.findAll();
        ArrayList<TeacherDto> teacherDtoArrayList = new ArrayList<>();
        all.forEach(teacherEntity -> {
            TeacherDto teacherDto = new TeacherDto();
            teacherDto.setId(teacherEntity.getId());
            teacherDto.setName(teacherEntity.getName());
            teacherDto.setAddress(teacherEntity.getAddress());
            teacherDto.setNic(teacherEntity.getNic());
            teacherDto.setDepartment(teacherEntity.getDepartment());
            teacherDto.setGender(teacherEntity.getGender());
            teacherDto.setSchoolId(teacherEntity.getSchoolId());
            teacherDto.setPhone(teacherEntity.getPhone());

            teacherDtoArrayList.add(teacherDto);
        });
        return teacherDtoArrayList;
    }

    @Override
    public List<TeacherDto> searchByName(String name) {
        List<TeacherEntity> teachers = repository.findByNameContainingIgnoreCase(name);
        List<TeacherDto> teacherDtoList = new ArrayList<>();

        teachers.forEach(teacherEntity -> {
            TeacherDto teacherDto = new TeacherDto();
            teacherDto.setId(teacherEntity.getId());
            teacherDto.setName(teacherEntity.getName());
            teacherDto.setAddress(teacherEntity.getAddress());
            teacherDto.setNic(teacherEntity.getNic());
            teacherDto.setDepartment(teacherEntity.getDepartment());
            teacherDto.setGender(teacherEntity.getGender());
            teacherDto.setSchoolId(teacherEntity.getSchoolId());
            teacherDto.setPhone(teacherEntity.getPhone());

            teacherDtoList.add(teacherDto);
        });
        return teacherDtoList;
    }
}
