package com.example.EmployeeManagement;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
    @Autowired
    private EmployeeService service;

    @PostMapping
    public Employee createEmployee(@Valid @RequestBody Employee employee){
        return service.saveEmployee(employee);
    }

    @GetMapping
    public Page<Employee> getAllEmployees(
            @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size){
        return service.getAllEmployee(page, size);
    }

    @GetMapping("/{id}")
    public Employee getEmployee(@PathVariable Long id){
        return service.getEmployeeById(id);
    }

    @PutMapping("/{id}")
    public Employee updateEmployee(
            @PathVariable Long id, @Valid @RequestBody Employee employee){
        return service.updateEmployee(id, employee);
    }

    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Long id){
        service.deleteEmployee(id);
        return "Employee Deleted Successfully";
    }

    @GetMapping("/department/{dept}")
    public Page<Employee> getByDepartment(
            @PathVariable String dept,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        return service.getByDepartment(dept, page,size);

    }
}
