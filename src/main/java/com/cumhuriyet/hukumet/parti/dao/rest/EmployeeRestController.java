package com.cumhuriyet.hukumet.parti.dao.rest;

import com.cumhuriyet.hukumet.parti.dao.EmployeeDAO;
import com.cumhuriyet.hukumet.parti.entity.Employee;
import com.cumhuriyet.hukumet.parti.service.EmployeeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class EmployeeRestController {

    private EmployeeService employeeService;

    public EmployeeRestController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/employees")
    public List<Employee> findAll(){
        return employeeService.findAll();
    }
}
