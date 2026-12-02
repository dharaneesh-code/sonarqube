package com.example;

import java.util.logging.Logger;
import java.util.logging.level;

public class Hello {

    private static final Logger LOGGER =
            Logger.getLogger(Hello.class.getName());

    public static void main(String[] args) {

        int a = 20;
        int b = 10;

        // Addition
        int sum = a + b;
        LOGGER.log(Level.INFO,"Addition:{0}",sum);

        // Subtraction
        int difference = a - b;
        LOGGER.log(Level.INFO,"Subtraction:{0}",difference);

        // Multiplication
        int product = a * b;
        LOGGER.log(Level.INFO,"Multiplication:{0}",product);
    }
}
