package com.cognizant.tdd;

public class CalculatorService {
    
    private MathOperation mathOperation;

    public CalculatorService(MathOperation mathOperation) {
        this.mathOperation = mathOperation;
    }

    public int performAddition(int a, int b) {
        return mathOperation.add(a, b);
    }

    public int performDivision(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot divide by zero!");
        }
        return mathOperation.divide(a, b);
    }
}
