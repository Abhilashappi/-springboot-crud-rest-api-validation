package net.alanbinu.springboot.springbootcrudrestapivalidation.service;

import java.util.List;
import net.alanbinu.springboot.springbootcrudrestapivalidation.model.Employee;

public interface EmployeeService {

    List<Employee> getAllEmployees();

    Employee getEmployeeById(Long id);

    Employee createEmployee(Employee employee);

    Employee updateEmployee(Long id, Employee employeeDetails);

    void deleteEmployee(Long id);
}
