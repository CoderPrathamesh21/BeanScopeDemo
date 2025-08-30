package com.cp.EmployeeDemo.demo.controller;

import com.cp.EmployeeDemo.demo.dto.EmployeeDTO;
import com.cp.EmployeeDemo.demo.entity.Employee;
import com.cp.EmployeeDemo.demo.entity.NewEmployee;
import com.cp.EmployeeDemo.demo.entity.User;
import com.cp.EmployeeDemo.demo.service.EmployeeService;
import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
//@Scope("prototype")
//@Scope("request")
@Scope("session")
public class EmployeeController {


    @Autowired
    EmployeeService employeeService;

    @Autowired
    User user;

    //    Commenting this for session bean scope
//    @Autowired
//    NewEmployee newEmployee;

    public EmployeeController() {
        System.out.println("Employee controller init");
    }

//    This init method is for singleton, prototype, request
//    @PostConstruct
//    public void init() {
//        System.out.println("Employee controller hashcode " + this.hashCode()+ " " + "User object hashcode " + user.hashCode() + " " +
//                            "NewEmployee object hashcode " + newEmployee.hashCode());
//    }

    //this init method is for session
    @PostConstruct
    public void init() {
        System.out.println("Employee controller hashcode " + this.hashCode()+ " " + "User object hashcode " + user.hashCode());
    }

    @GetMapping(path = "/fetchUser")
    public ResponseEntity<String> getEmployeeDetails() {
        System.out.println("fetch employee api");
        return ResponseEntity.status(HttpStatus.OK).body("ok");
    }

    @GetMapping(path = "/logout")
    public ResponseEntity<String> logout(HttpServletRequest request) {
        System.out.println("logout");
        request.getSession().invalidate();
        return ResponseEntity.status(HttpStatus.OK).body("ok");
    }

    @GetMapping("/getEmployee/{id}")
    public ResponseEntity<EmployeeDTO> getEmployee(@PathVariable Integer id) {
        EmployeeDTO employee = employeeService.getEmployee(id);
        System.out.println("Employee got by id");
        return ResponseEntity.ok(employee);
    }
}
