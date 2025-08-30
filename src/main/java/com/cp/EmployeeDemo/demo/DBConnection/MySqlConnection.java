package com.cp.EmployeeDemo.demo.DBConnection;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(prefix = "sqlconnection", value = "enabled", havingValue = "true", matchIfMissing = false)
@Profile("dev")
public class MySqlConnection {

    @Value("${username}")
    String username;

    @Value("${password}")
    String password;

    @PostConstruct
    public void init() {
        System.out.println("MySqlConnection init");
        System.out.println("Username " + username + " | " + "Password " + password);
    }

    public MySqlConnection() {
        //System.out.println("MySqlConnection init");

    }
}
