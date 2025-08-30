package com.cp.EmployeeDemo.demo.service;

import com.cp.EmployeeDemo.demo.dto.EmployeeDTO;
import com.cp.EmployeeDemo.demo.entity.Employee;
import com.cp.EmployeeDemo.demo.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    @Autowired
    EmployeeRepository employeeRepository;

    public EmployeeDTO getEmployee(Integer id) {
        Employee employee = employeeRepository.getEmployee(id);
        EmployeeDTO employeeDTO = new EmployeeDTO();
        return employeeDTO.EmployeeMapper(employee);

    }
}
