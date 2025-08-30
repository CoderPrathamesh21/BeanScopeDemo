package com.cp.EmployeeDemo.demo.DBConnection;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(prefix = "nosqlconnection", value = "enabled", havingValue = "create", matchIfMissing = false)
@Profile("prod")
public class NoSqlConnection {

    @Value("${username}")
    String username;

    @Value("${password}")
    String password;

    @PostConstruct
    public void init() {
        System.out.println("NoSqlConnection init");
        System.out.println("Username " + username + " | " + "Password " + password);
    }

    public NoSqlConnection() {
        System.out.println("NoSqlConnection init");
    }
}
