package com.cp.EmployeeDemo.demo.entity;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

//@Component
//@Scope("prototype")
public class NewEmployee {

//    @Autowired
//    User user;

    public NewEmployee() {
        System.out.println("NewEmployee init");
    }

//    This one is for prototype
//    @PostConstruct
//    public void init() {
//        System.out.println("NewEmployee object hashcode " + this.hashCode());
//    }

    // This is commenting for
//    @PostConstruct
//    public void init() {
//        System.out.println("NewEmployee object hashcode " + this.hashCode() + " " + "User hashcode " + user.hashCode());
//    }
}
