package com.cp.EmployeeDemo.demo.repository;

import com.cp.EmployeeDemo.demo.entity.Employee;
import org.springframework.stereotype.Repository;

@Repository
public class EmployeeRepository {

    public Employee getEmployee(Integer id) {
        return new Employee(1, "Prathamesh", "IT", 25);
    }
}
