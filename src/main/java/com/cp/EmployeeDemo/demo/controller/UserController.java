package com.cp.EmployeeDemo.demo.controller;

import com.cp.EmployeeDemo.demo.entity.User;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
//@Scope("prototype")
@Scope("request")
public class UserController {

    @Autowired
    User user;

    public UserController() {
        System.out.println("User Controller init");
    }

    @PostConstruct
    public void init() {
        System.out.println("User controller hashcode " + this.hashCode() + " " + "User object hashcode " + user.hashCode());
    }

    @GetMapping(path = "/fetchUser1")
    public ResponseEntity<String> getUserDetails() {
        System.out.println("fetch user api");
        return ResponseEntity.status(HttpStatus.OK).body("ok");
    }
}
