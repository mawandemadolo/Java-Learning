
/**
 * INTERFACE CONCEPT EXPLANATION:
 * An interface is like a contract that defines WHAT methods a class must have,
 * but not HOW they should be implemented. Think of it as a blueprint.
 */

// This is an interface - it's like a contract or agreement
public interface Animal {
    
    // Abstract methods: These are method signatures WITHOUT implementation
    // Any class that "implements" this interface MUST provide these methods
    // Note: All methods in an interface are implicitly public and abstract
    public void animalSound();  // Every animal must make a sound
    public void run();          // Every animal must be able to run
}

/**
 * IMPLEMENTATION CLASSES:
 * Classes that "implement" an interface must provide concrete implementations
 * for ALL methods declared in the interface
 */

// Pig class "implements" the Animal interface
// This means Pig PROMISES to provide implementations for animalSound() and run()
class Pig implements Animal {
    
    // REQUIRED: Must implement animalSound() because Animal interface demands it
    @Override  // Good practice: indicates we're implementing an interface method
    public void animalSound() {
        System.out.println("The pig says: wee wee");
    }
    
    // REQUIRED: Must implement run() because Animal interface demands it
    @Override
    public void run() {
        System.out.println("The pig runs");
    }
}

// Dog class also implements the same Animal interface
// But provides its OWN unique implementation of the required methods
class Dog implements Animal {
    
    // Same method signature as Pig, but DIFFERENT implementation
    @Override
    public void animalSound() {
        System.out.println("The dog says: bow wow");
    }
    
    // Same method signature as Pig, but DIFFERENT implementation
    @Override
    public void run() {
        System.out.println("The dog runs");
    }
}

// Main class to demonstrate the interface concept
class Main {
    public static void main(String[] args) {
        
        /**
         * POLYMORPHISM IN ACTION:
         * Both Pig and Dog implement Animal interface, so they can be treated
         * as Animal objects. Each will execute their own version of the methods.
         */
        
        // Create Pig object - it has animalSound() and run() because it implements Animal
        Pig myPig = new Pig();
        myPig.animalSound();  // Calls Pig's version: "wee wee"
        myPig.run();          // Calls Pig's version of run
        
        System.out.println(); // Empty line for better output formatting
        
        // Create Dog object - it also has animalSound() and run() because it implements Animal
        Dog myDog = new Dog();
        myDog.animalSound();  // Calls Dog's version: "bow wow"
        myDog.run();          // Calls Dog's version of run
        
        /**
         * KEY BENEFITS OF INTERFACES:
         * 1. STANDARDIZATION: All animals must have animalSound() and run()
         * 2. FLEXIBILITY: Each animal can implement these methods differently
         * 3. POLYMORPHISM: We can treat different animals the same way
         * 4. MULTIPLE INHERITANCE: A class can implement multiple interfaces
         */
    }
}
