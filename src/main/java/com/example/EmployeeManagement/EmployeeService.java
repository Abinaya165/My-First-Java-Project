package com.example.EmployeeManagement;

import org.springframework.data.domain.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepository repository;
    public Employee saveEmployee(Employee employee){
        return repository.save(employee);
    }

    public Page<Employee> getAllEmployee(int page, int size){
        Pageable pageable=PageRequest.of(page,size);
        return repository.findAll(pageable);
    }

    public Employee getEmployeeById(Long id){
        return repository.findById(id).orElseThrow(()->new RuntimeException("Employee Not Found"));
    }

    public Employee updateEmployee(Long id, Employee employee){
        Employee existing=getEmployeeById(id);
        existing.setName(employee.getName());
        existing.setEmail(employee.getEmail());
        existing.setDepartment(employee.getDepartment());
        existing.setSalary(employee.getSalary());
        return repository.save(existing);
    }

    public void deleteEmployee(Long id){
        repository.deleteById(id);
    }

    public Page<Employee> getByDepartment(String department, int page, int size){
        Pageable pageable=PageRequest.of(page, size);
        return repository.findByDepartment(department,pageable);
    }
}
