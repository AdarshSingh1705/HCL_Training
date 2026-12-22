package com.adarsh;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

public class MyApp {

    private static final Logger logger = LogManager.getLogger(MyApp.class);

    public static void main(String[] args) {

        logger.trace("This is a TRACE message");

        logger.debug("This is a DEBUG message");

        logger.info("Application started successfully");

        logger.warn("This is a warning message");

        logger.error("Something went wrong");

        logger.fatal("Critical error occurred");

    }
}
