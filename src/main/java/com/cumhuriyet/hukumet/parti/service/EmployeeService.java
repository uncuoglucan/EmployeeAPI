package com.cumhuriyet.hukumet.parti.service;

import com.cumhuriyet.hukumet.parti.entity.Employee;

import java.util.List;

public interface EmployeeService {

    List<Employee> findAll();

    Employee findById(int theId);

    Employee save(Employee theEmployee);

    void deleteById(int theId);
}
