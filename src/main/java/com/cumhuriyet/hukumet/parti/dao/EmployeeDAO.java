package com.cumhuriyet.hukumet.parti.dao;

import com.cumhuriyet.hukumet.parti.entity.Employee;

import java.util.List;

public interface EmployeeDAO {

    List<Employee> findall();

    Employee findById(int theId);

    Employee save(Employee theEmployee);

    void deleteById(int theId);
}
