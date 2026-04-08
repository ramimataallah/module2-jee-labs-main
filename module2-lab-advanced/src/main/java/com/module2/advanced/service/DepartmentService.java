package com.module2.advanced.service;

import com.module2.advanced.dto.DepartmentRequestDto;
import com.module2.advanced.dto.DepartmentResponseDto;

import java.util.List;

public interface DepartmentService {

    DepartmentResponseDto create(DepartmentRequestDto requestDto);

    List<DepartmentResponseDto> getAll();
}
