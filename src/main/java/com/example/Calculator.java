
package com.example;

public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public int divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return a / b;
    }

    // Intentional code smell: high cognitive complexity
    public void messyMethod(int a) {
        if (a > 0) {
            if (a > 10) {
                if (a > 20) {
                    if (a > 30) {
                        if (a > 40) {
                            if (a > 50) {
                                if (a > 60) {
                                    if (a > 70) {
                                        System.out.println("Very large");
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
