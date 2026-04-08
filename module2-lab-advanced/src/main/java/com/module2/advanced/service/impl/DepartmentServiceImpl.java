package com.module2.advanced.service.impl;

import com.module2.advanced.dto.DepartmentRequestDto;
import com.module2.advanced.dto.DepartmentResponseDto;
import com.module2.advanced.entity.Department;
import com.module2.advanced.exception.BusinessException;
import com.module2.advanced.repository.DepartmentRepository;
import com.module2.advanced.service.DepartmentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentServiceImpl(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    @Override
    public DepartmentResponseDto create(DepartmentRequestDto requestDto) {
        departmentRepository.findByName(requestDto.getName())
                .ifPresent(d -> {
                    throw new BusinessException("Department name already exists");
                });

        Department department = new Department();
        department.setName(requestDto.getName());

        Department saved = departmentRepository.save(department);
        return new DepartmentResponseDto(saved.getId(), saved.getName());
    }

    @Override
    public List<DepartmentResponseDto> getAll() {
        return departmentRepository.findAll()
                .stream()
                .map(d -> new DepartmentResponseDto(d.getId(), d.getName()))
                .toList();
    }
}
