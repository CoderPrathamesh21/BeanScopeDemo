package com.cp.EmployeeDemo.demo.entity;

import jakarta.annotation.PostConstruct;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Entity
public class Employee {
    @Id
    Integer id;
    String name;
    String dept;
    Integer age;

//    @Autowired
//    User user;

    public Employee() {
        //System.out.println("Employee init");
    }

    @PostConstruct
    public void init() {
        System.out.println("Employee hashcode " + this.hashCode());
    }

    public Employee(Integer id, String name, String dept, Integer age) {
        this.id = id;
        this.name = name;
        this.dept = dept;
        this.age = age;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDept() {
        return dept;
    }

    public Integer getAge() {
        return age;
    }
}
