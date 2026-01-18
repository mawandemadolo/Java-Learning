package com.lq.generics;

/**
 * Demonstrates bounded type parameters to find maximum of three comparable values.
 * 
 * @author Mawande Madolo (madolo@)
 */
public class Maximum {
    /**
     * Returns the maximum of three comparable values.
     * 
     * @param <T> the type of values to compare (must implement Comparable)
     * @param x first value
     * @param y second value
     * @param z third value
     * @return the maximum value
     */
    public static <T extends Comparable<T>> T maximum(T x, T y, T z) {
        T max = x;
        if (y.compareTo(max) > 0) {
            max = y;
        }
        if (z.compareTo(max) > 0) {
            max = z;
        }
        return max;
    }
}
