package com.icet.service;

import com.icet.dto.ParentDto;

import java.util.List;

public interface ParentService {
    void addParent(ParentDto parentDto);
    List<ParentDto> getAllParents();
}