package com.module2.advanced.service;

import com.module2.advanced.dto.EmployeeRequestDto;
import com.module2.advanced.dto.EmployeeResponseDto;
import org.springframework.data.domain.Page;

public interface EmployeeService {

    EmployeeResponseDto create(EmployeeRequestDto requestDto);

    EmployeeResponseDto getById(Long id);

    Page<EmployeeResponseDto> getAll(int page, int size, String sortBy, String sortDir);

    Page<EmployeeResponseDto> getByDepartment(Long departmentId, int page, int size, String sortBy, String sortDir);

    Page<EmployeeResponseDto> getByMinSalary(Double minSalary, int page, int size, String sortBy, String sortDir);

    EmployeeResponseDto update(Long id, EmployeeRequestDto requestDto);

    void delete(Long id);
}
