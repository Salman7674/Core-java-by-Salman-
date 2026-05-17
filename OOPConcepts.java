// Abstraction: Hiding internal details and showing functionality.
// We use an abstract class 'Animal'.
abstract class Animal {
    // Encapsulated field (private)
    private String name;

    public Animal(String name) {
        this.name = name;
    }

    // Getter for the encapsulated field
    public String getName() {
        return name;
    }

    // Setter for the encapsulated field
    public void setName(String name) {
        this.name = name;
    }

    // Abstract method (does not have a body)
    public abstract void makeSound();
    
    // Regular method
    public void sleep() {
        System.out.println(name + " is sleeping. Zzz...");
    }
}

// Inheritance: Dog inherits from Animal
class Dog extends Animal {
    private String breed;

    public Dog(String name, String breed) {
        // Calling the constructor of the parent class (Animal)
        super(name);
        this.breed = breed;
    }

    public String getBreed() {
        return breed;
    }

    // Polymorphism (Runtime / Method Overriding): Overriding the abstract method from Animal
    @Override
    public void makeSound() {
        System.out.println(getName() + " says: Woof Woof!");
    }
    
    // Polymorphism (Compile-time / Method Overloading):
    public void fetch(String item) {
        System.out.println(getName() + " is fetching the " + item + ".");
    }
    
    public void fetch(String item, int times) {
        System.out.println(getName() + " is fetching the " + item + " " + times + " times.");
    }
}

// Inheritance: Cat inherits from Animal
class Cat extends Animal {
    public Cat(String name) {
        super(name);
    }

    // Polymorphism (Runtime / Method Overriding)
    @Override
    public void makeSound() {
        System.out.println(getName() + " says: Meow!");
    }
}

public class OOPConcepts {
    public static void main(String[] args) {
        System.out.println("--- Object-Oriented Programming (OOP) Concepts in Java ---");

        // 1. Encapsulation: Data is hidden in objects, accessed via methods
        // 2. Inheritance: Dog and Cat inherit common properties from Animal
        Dog myDog = new Dog("Buddy", "Golden Retriever");
        Cat myCat = new Cat("Whiskers");

        System.out.println("\nDog Details:");
        System.out.println("Name: " + myDog.getName() + ", Breed: " + myDog.getBreed());

        System.out.println("\nCat Details:");
        System.out.println("Name: " + myCat.getName());

        System.out.println("\n--- Abstraction & Polymorphism ---");
        // 3. Abstraction: Animal reference holding a Dog or Cat object
        // 4. Polymorphism (Runtime/Overriding): Same method call acts differently based on the object type
        Animal animal1 = myDog;
        Animal animal2 = myCat;

        animal1.makeSound(); // Calls Dog's overridden method
        animal1.sleep();

        animal2.makeSound(); // Calls Cat's overridden method
        animal2.sleep();
        
        System.out.println("\n--- Polymorphism (Compile-time/Overloading) ---");
        myDog.fetch("ball");
        myDog.fetch("stick", 3);
    }
}
