package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class CalculatorTest {

    @Test
    void testAddingOfTwoIntegerNumbersWithinIntegerRange() {
        // create an object of the Calculator class
        Main.Calculator calculatorTestObj = new Main.Calculator();

        // call method being tested with test data
        int resultReturned = calculatorTestObj.addTwoIntegerNumbers(5,10);

        // check if actual value is equal to expected value
        Assertions.assertEquals( 15, resultReturned);
    }
}