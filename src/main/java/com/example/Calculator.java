
package com.example;

public class Calculator {

    public int add(int a, int b) {
        System.out.println("Addition performed");
        return a + b;
    }

    public int subtract(int a, int b) {
        System.out.println("Subtraction performed");
        return a - b;
    }

    public int multiply(int a, int b) {
        System.out.println("Multiplication performed");
        return a * b;
    }

    public int divide(int a, int b) {
        System.out.println("Division performed");

        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }

        return a / b;
    }
}