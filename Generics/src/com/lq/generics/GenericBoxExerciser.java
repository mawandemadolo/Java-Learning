package com.lq.generics;

/**
 * Driver class to demonstrate GenericBox usage with different types.
 * 
 * @author Mawande Madolo (madolo@)
 */
public class GenericBoxExerciser {
    public static void main(String[] args) {
        // Test with different types
        GenericBox<String> stringBox = new GenericBox<>();
        GenericBox<Integer> intBox = new GenericBox<>();
        GenericBox<Double> doubleBox = new GenericBox<>();
        
        // Set values
        stringBox.setT("Generic Programming");
        intBox.setT(42);
        doubleBox.setT(3.14159);
        
        // Display results
        System.out.println("String Box: " + stringBox.getT());
        System.out.println("Integer Box: " + intBox.getT());
        System.out.println("Double Box: " + doubleBox.getT());
        
        // Test with custom object
        GenericBox<Person> personBox = new GenericBox<>();
        personBox.setT(new Person("Alice", 30));
        System.out.println("Person Box: " + personBox.getT());
    }
    
    static class Person {
        private String name;
        private int age;
        
        public Person(String name, int age) {
            this.name = name;
            this.age = age;
        }
        
        @Override
        public String toString() {
            return name + " (" + age + ")";
        }
    }
}