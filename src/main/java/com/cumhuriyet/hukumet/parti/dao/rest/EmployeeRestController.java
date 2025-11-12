package com.cumhuriyet.hukumet.parti.dao.rest;

import com.cumhuriyet.hukumet.parti.dao.EmployeeDAO;
import com.cumhuriyet.hukumet.parti.entity.Employee;
import com.cumhuriyet.hukumet.parti.service.EmployeeService;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class EmployeeRestController {

    private EmployeeService employeeService;
    private ObjectMapper objectMapper;

    public EmployeeRestController(EmployeeService employeeService,
                                  ObjectMapper objectMapper) {
        this.employeeService = employeeService;
        this.objectMapper = objectMapper;
    }

    @GetMapping("/employees")
    public List<Employee> findAll(){
        return employeeService.findAll();
    }

    @GetMapping("/employees/{employeeId}")
    public Employee getEmployee(@PathVariable int employeeId) {
        Employee employee = employeeService.findById(employeeId);

        if (employee == null) {
            throw new RuntimeException("Employee id not found - " + employeeId);
        }

        return employee;
    }

    @PostMapping("/employees")
    public Employee addEmployee(@RequestBody Employee theEmployee) {
        theEmployee.setId(0);
        Employee employee = employeeService.save(theEmployee);

        if (employee == null) {
            throw new RuntimeException("Employee id not found - " + employee);
        }

        return employee;
    }

    @PutMapping("/employees")
    public Employee updateEmployee(@RequestBody Employee theEmployee) {

        Employee employee = employeeService.save(theEmployee);
        return employee;
    }

    @DeleteMapping("/employees/{employeeId}")
    public String deleteEmployee(@PathVariable int employeeId) {
        Employee tempEmployee = employeeService.findById(employeeId);

        if(tempEmployee == null) {
            throw new RuntimeException("Employee id not found - " + employeeId);
        }

        employeeService.deleteById(employeeId);


        return "Deleted employee id - " + employeeId;
    }

    @PatchMapping("/employees/{employeeId}")
    public Employee patchEmployee(@PathVariable int employeeId,
                                  @RequestBody Map<String, Object> employeePatch) {

        Employee existingEmployee = employeeService.findById(employeeId);

        if (existingEmployee == null) {
            throw new RuntimeException("Employee id not found - " + employeeId);
        }

        if(employeePatch.containsKey("id")) {
           throw new RuntimeException("Employee id cannot be updated - " + employeeId);
        }

        Employee patchedEmployee = apply(employeePatch, existingEmployee);

        Employee employee = employeeService.save(patchedEmployee);
        return employee;
    }

    private Employee apply(Map<String, Object> employeePatch, Employee existingEmployee) {

        ObjectNode employeeNode = objectMapper.convertValue(existingEmployee, ObjectNode.class);
        ObjectNode patchNode = objectMapper.convertValue(employeePatch, ObjectNode.class);
        employeeNode.setAll(patchNode);
        return objectMapper.convertValue(employeeNode, Employee.class);
    }

}
