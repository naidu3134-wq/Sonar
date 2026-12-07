package com.example;

import java.util.logging.Logger;

public class Calculation {

    private static final Logger LOGGER = Logger.getLogger(Calculation.class.getName());

    public boolean isPositive(int number) {
        LOGGER.fine(() -> "Checking if number is positive: " + number);
        return number > 0;
    }
}
