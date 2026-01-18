package org.example;

public class Main {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        
        System.out.println("Calculator Demo:");
        System.out.println("5 + 10 = " + calc.addTwoIntegerNumbers(5, 10));
        System.out.println("5² = " + calc.squareOfSingleIntegerNumber(5));
        System.out.println("20 / 4 = " + calc.divideTwoIntegerNumbers(20, 4));
    }
}