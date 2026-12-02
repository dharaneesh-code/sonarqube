package com.example;

import java.util.logging.Logger;

public class Hello {

    private static final Logger logger =
            Logger.getLogger(Hello.class.getName());

    public static void main(String[] args) {

        int a = 20;
        int b = 10;

        // Addition
        int sum = a + b;
        logger.info("Addition: " + sum);

        // Subtraction
        int difference = a - b;
        logger.info("Subtraction: " + difference);

        // Multiplication
        int product = a * b;
        logger.info("Multiplication: " + product);

        // Division with zero check
        if (b != 0) {
            int division = a / b;
            logger.info("Division: " + division);
        } else {
            logger.warning("Cannot divide by zero");
        }

        logger.info("Hello SonarQube!");
    }
}
