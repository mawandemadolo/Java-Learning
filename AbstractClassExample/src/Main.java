// Abstract class - cannot be instantiated directly
// Serves as a blueprint for subclasses
abstract class Animal{
    // Abstract method - has no implementation in the abstract class
    // MUST be implemented by any concrete subclass
    // This enforces a contract: all animals must make a sound
    public abstract void animalSound();
    
    // Concrete method - has implementation in the abstract class
    // Inherited by all subclasses, can be used as-is or overridden
    public void sleep(){
        System.out.println("Zzz");
    }
}

// Concrete class extending the abstract Animal class
// Must implement ALL abstract methods from parent class
class Pig extends Animal{
    // Required implementation of the abstract method
    // This is how abstraction enforces consistent behavior across subclasses
    public void animalSound(){
        System.out.println("The pig says: wee wee");
    }
    // Note: sleep() method is inherited from Animal class
}

class Main{
    public static void main(String[] args){
        // Cannot do: Animal myAnimal = new Animal(); // Compilation error!
        // Abstract classes cannot be instantiated
        
        // Can create instances of concrete subclasses
        Pig myPig = new Pig();
        
        // Calls the implemented abstract method
        myPig.animalSound();
        
        // Calls the inherited concrete method
        myPig.sleep();
        
        // Polymorphism with abstract classes:
        // Animal reference can point to concrete subclass objects
        Animal myAnimal = new Pig();
        myAnimal.animalSound(); // Calls Pig's implementation
        myAnimal.sleep();       // Calls inherited method
    }
}