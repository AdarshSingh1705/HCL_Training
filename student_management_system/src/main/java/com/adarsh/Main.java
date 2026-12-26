package com.adarsh;

import com.adarsh.config.DatabaseConnection;
import com.adarsh.controller.MenuController;
import com.adarsh.dao.StudentDAOImpl;
import com.adarsh.service.StudentService;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.sql.Connection;

public class Main {

    private static final Logger log = LogManager.getLogger(Main.class);
    public static void main(String[] args) {
        try (Connection ignored = DatabaseConnection.getConnection()) {
            log.info("Student Management System started");
            new MenuController(new StudentService(new StudentDAOImpl())).start();
            log.info("Student Management System closed");
        } catch (Exception e) {
            System.err.println("Startup failed: " + e.getMessage());
            log.error("Could not start application", e);
        }
    }
}
