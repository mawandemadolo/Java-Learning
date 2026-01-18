package com.lq.generics;
import static java.lang.System.out;

/**
 * Driver class to demonstrate Maximum class with different comparable types.
 * 
 * @author Mawande Madolo (madolo@)
 */
public class MaximumExerciser {
    public static void main(String[] args) {
        out.printf("Max of %d, %d and %d is %d\n\n", 3, 4, 5, Maximum.maximum(3, 4, 5));
        out.printf("Max of %.1f,%.1f and %.1f is %.1f\n\n", 6.6, 8.8, 7.7, Maximum.maximum(6.6, 8.8, 7.7));
        out.printf("Max of %s, %s and %s is %s\n", "pear", "apple", "orange", Maximum.maximum("pear", "apple", "orange"));
    }
}
