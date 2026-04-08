package com.module2.advanced.service.impl;

import com.module2.advanced.dto.EmployeeRequestDto;
import com.module2.advanced.dto.EmployeeResponseDto;
import com.module2.advanced.entity.Department;
import com.module2.advanced.entity.Employee;
import com.module2.advanced.exception.BusinessException;
import com.module2.advanced.exception.ResourceNotFoundException;
import com.module2.advanced.repository.DepartmentRepository;
import com.module2.advanced.repository.EmployeeRepository;
import com.module2.advanced.service.EmployeeService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository, DepartmentRepository departmentRepository) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
    }

    @Override
    public EmployeeResponseDto create(EmployeeRequestDto requestDto) {
        if (employeeRepository.existsByEmail(requestDto.getEmail())) {
            throw new BusinessException("Employee email already exists");
        }

        Department department = departmentRepository.findById(requestDto.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id " + requestDto.getDepartmentId()));

        Employee employee = new Employee();
        employee.setFullName(requestDto.getFullName());
        employee.setEmail(requestDto.getEmail());
        employee.setSalary(requestDto.getSalary());
        employee.setDepartment(department);

        Employee saved = employeeRepository.save(employee);
        return mapToResponse(saved);
    }

    @Override
    public EmployeeResponseDto getById(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id " + id));
        return mapToResponse(employee);
    }

    @Override
    public Page<EmployeeResponseDto> getAll(int page, int size, String sortBy, String sortDir) {
        Pageable pageable = buildPageable(page, size, sortBy, sortDir);
        return employeeRepository.findAll(pageable).map(this::mapToResponse);
    }

    @Override
    public Page<EmployeeResponseDto> getByDepartment(Long departmentId, int page, int size, String sortBy, String sortDir) {
        departmentRepository.findById(departmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id " + departmentId));

        Pageable pageable = buildPageable(page, size, sortBy, sortDir);
        return employeeRepository.findByDepartmentId(departmentId, pageable).map(this::mapToResponse);
    }

    @Override
    public Page<EmployeeResponseDto> getByMinSalary(Double minSalary, int page, int size, String sortBy, String sortDir) {
        if (minSalary == null || minSalary < 0) {
            throw new BusinessException("minSalary must be >= 0");
        }

        Pageable pageable = buildPageable(page, size, sortBy, sortDir);
        return employeeRepository.findBySalaryGreaterThanEqual(minSalary, pageable).map(this::mapToResponse);
    }

    @Override
    public EmployeeResponseDto update(Long id, EmployeeRequestDto requestDto) {
        Employee existing = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id " + id));

        Department department = departmentRepository.findById(requestDto.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id " + requestDto.getDepartmentId()));

        if (!existing.getEmail().equals(requestDto.getEmail()) && employeeRepository.existsByEmail(requestDto.getEmail())) {
            throw new BusinessException("Employee email already exists");
        }

        existing.setFullName(requestDto.getFullName());
        existing.setEmail(requestDto.getEmail());
        existing.setSalary(requestDto.getSalary());
        existing.setDepartment(department);

        Employee updated = employeeRepository.save(existing);
        return mapToResponse(updated);
    }

    @Override
    public void delete(Long id) {
        Employee existing = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id " + id));
        employeeRepository.delete(existing);
    }

    private Pageable buildPageable(int page, int size, String sortBy, String sortDir) {
        Sort sort = "desc".equalsIgnoreCase(sortDir)
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();
        return PageRequest.of(page, size, sort);
    }

    private EmployeeResponseDto mapToResponse(Employee employee) {
        return new EmployeeResponseDto(
                employee.getId(),
                employee.getFullName(),
                employee.getEmail(),
                employee.getSalary(),
                employee.getDepartment().getId(),
                employee.getDepartment().getName()
        );
    }
}
