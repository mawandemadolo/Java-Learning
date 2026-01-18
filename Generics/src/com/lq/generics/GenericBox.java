package com.lq.generics;

/**
 * A generic box class that can hold any type of object.
 * 
 * @param <T> the type of object this box will hold
 * @author Mawande Madolo (madolo@)
 */
public class GenericBox<T> {
    private T t;

    /**
     * @return the t
     */
    public T getT() {
        return t;
    }

    /**
     * @param t the t to set
     */
    public void setT(T t) {
        this.t = t;
    }

   public static void main(String[] args) {
        GenericBox<Integer> integerBox = new GenericBox<>();
        GenericBox<String> stringBox = new GenericBox<>();

        integerBox.setT(10);
        stringBox.setT("Hello World");

        System.out.printf("Integer Value : %d\n", integerBox.getT());
        System.out.printf("String Value : %s\n", stringBox.getT());
    }
}
