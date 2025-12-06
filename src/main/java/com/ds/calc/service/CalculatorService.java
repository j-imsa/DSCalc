package com.ds.calc.service;

import org.springframework.stereotype.Service;

@Service
public class CalculatorService {

    public double sum(double a, double b) {
        return a + b;
    }

    public double min(double a, double b) {
        return a - b;
    }

    public double divide(double a, double b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return a / b;
    }

    public double times(double a, double b) {
        return a * b;
    }
}