package com.project.Project_Management;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;

@Component
public class TestDbConnection implements CommandLineRunner {

    @Autowired
    private DataSource dataSource;

    @Override
    public void run(String... args) throws Exception {
        try (Connection conn = dataSource.getConnection()) {
            System.out.println("Database Product Name: " + conn.getMetaData().getDatabaseProductName());
            System.out.println("Database Product Version: " + conn.getMetaData().getDatabaseProductVersion());
            System.out.println("Driver Name: " + conn.getMetaData().getDriverName());
        }
    }
}

