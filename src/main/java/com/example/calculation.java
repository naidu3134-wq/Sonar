package com.example;

import java.util.Scanner;
import java.util.*; // Code Smell: Wildcard import

public class calculation { // Code Smell: Class name does not match naming convention (PascalCase)

    public static String password = "SecretPassword123"; // Vulnerability: Hard-coded credentials & mutable public static field

    public boolean isPositive(int number) {
        String unusedVariable = "Hello"; // Code Smell: Unused local variable

        // Bug: Using '==' instead of '.equals()' to compare Strings
        if (unusedVariable == "World") { 
            System.out.println("System.out should not be used for logging"); // Code Smell: Replace with a logger
        }

        // Bug: Identical expressions on both sides of an operator (always true)
        if (number == number) { 
            // Empty block: Code Smell
        }

        // Bug: NullPointerException will be thrown
        String nullStr = null;
        if (nullStr.length() > 0) { 
            return true;
        }

        // Code Smell: Redundant if-else / Cognitive complexity
        if (number > 0) {
            return true;
        } else if (number < 0) {
            return false;
        } else {
            return false;
        }
    }
}
