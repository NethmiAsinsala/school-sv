package com.icet.service;

import com.icet.dto.ExamDto;
import com.icet.dto.MarkDto;

import java.util.List;

public interface ExamService {
    void createExam(ExamDto examDto);
    List<ExamDto> getAllExams();

    void addMarks(MarkDto markDto);
    List<MarkDto> getMarksByStudent(Integer studentId);
    List<MarkDto> getMarksByExam(Integer examId);
}