package com.cumhuriyet.hukumet.parti.dao;

import com.cumhuriyet.hukumet.parti.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepo extends JpaRepository <Employee, Integer> {

}
