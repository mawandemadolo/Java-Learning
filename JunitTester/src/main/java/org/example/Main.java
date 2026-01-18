package org.example;

public class Main {

    public static class Calculator {
        public int addTwoIntegerNumbers(int num1, int num2) {
            return num1 + num2;
        }
    }

    public static void main(String[] args) {
        Calculator calculatorObject = new Calculator();
        int result = calculatorObject.addTwoIntegerNumbers(2, 5);
        System.out.println("The sum is: " + result);
    }
}