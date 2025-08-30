package com.cp.EmployeeDemo.demo.entity;

import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;

@Component
//@Scope("prototype")
//@Scope(value = "request", proxyMode = ScopedProxyMode.TARGET_CLASS)
public class User {

    public User() {
        System.out.println("User initialized");
    }

    @PostConstruct
    public void init() {
        System.out.println("User object hashcode " + this.hashCode());
    }

}
