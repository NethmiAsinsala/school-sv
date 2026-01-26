package com.icet.service;

import com.icet.dto.ClassSubjectDto;
import com.icet.dto.TimeSlotDto;
import com.icet.dto.TimetableDto;

import java.util.List;

public interface TimetableService {
    void assignSubjectToClass(ClassSubjectDto dto);
    void createTimeSlot(TimeSlotDto dto);
    void createTimetableEntry(TimetableDto dto);

    List<TimetableDto> getTimetableByClass(Integer classId);
    List<ClassSubjectDto> getSubjectsByClass(Integer classId);
}