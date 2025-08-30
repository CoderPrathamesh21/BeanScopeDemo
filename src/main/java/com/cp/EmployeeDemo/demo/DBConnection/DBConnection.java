package com.cp.EmployeeDemo.demo.DBConnection;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class DBConnection {

//    @Autowired
//    //@Autowired(required = false)
//    MySqlConnection mySqlConnection;
//
//    @Autowired
//    //@Autowired(required = false)
//    NoSqlConnection noSqlConnection;
    @Value("${username}")
    String username;

    @Value("${password}")
    String password;

    @PostConstruct
    public void init() {
        System.out.println("DBConnection init");
        System.out.println("Username " + username + " | " + "Password " + password );
//        System.out.println("MySqlConnection " + mySqlConnection);
//        System.out.println("NoSqlConnection " + noSqlConnection);
    }
}
