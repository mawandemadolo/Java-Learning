package com.lq.generics;
import static java.lang.System.out;

/**
 * Demonstrates generic methods that can work with arrays of any type.
 * 
 * @author Mawande Madolo (madolo@)
 */
public class GenericMethod {
    /**
     * Prints all elements of an array of any type.
     * 
     * @param <E> the type of elements in the array
     * @param inputArray the array to print
     */
    public static <E> void printArray(E[] inputArray){
        for (E element : inputArray){
            out.printf("%s ", element);
        }
        out.println();
    }
}
