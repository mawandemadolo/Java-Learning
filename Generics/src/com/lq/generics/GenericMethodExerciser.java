package com.lq.generics;

/**
 * Driver class to demonstrate GenericMethod with different array types.
 * 
 * @author Mawande Madolo (madolo@)
 */
public class GenericMethodExerciser {
    public static void main(String[] args) {

        // Test with different array types
        Integer[] intArray = {1, 2, 3, 4, 5};
        Double[] doubleArray = {1.1, 2.2, 3.3, 4.4, 5.5};
        Character[] charArray = {'H', 'E', 'L', 'L', 'O'};

        System.out.println("Integer Array contains:");
        GenericMethod.printArray(intArray);

        System.out.println("\nDouble Array contains:");
        GenericMethod.printArray(doubleArray);

        System.out.println("\nCharacter Array contains:");
        GenericMethod.printArray(charArray);

    }
}
