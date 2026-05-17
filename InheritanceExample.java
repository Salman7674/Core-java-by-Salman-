/**
 * What is Inheritance?
 * Think of parents and children. A child gets traits from their parents,
 * like their last name or hair color.
 * 
 * In Java, if we have a general class (like "Vehicle"), we can create more
 * specific classes (like "Car" or "Bike") that automatically get all the features of the Vehicle.
 * This saves us from writing the same code over and over!
 * 
 * Key Concepts covered here:
 * 1. Single Inheritance: Class B extends Class A.
 * 2. Hierarchical Inheritance: Classes B and C both extend Class A.
 * 3. Multilevel Inheritance: Class C extends Class B, which extends Class A.
 * 4. Method Overriding: A child class providing a specific implementation of a parent's method.
 * 5. The 'super' Keyword: Used to refer to immediate parent class instance variable, method, or constructor.
 * 6. Constructor Chaining: Child constructors automatically call the parent constructor first.
 */

// ---------------------------------------------------------
// 1. Single Inheritance Base Class (Parent/Superclass)
// ---------------------------------------------------------
class Vehicle {
    String brand = "Ford"; // Every vehicle will have this brand

    // Parent Constructor
    public Vehicle() {
        System.out.println("1. Vehicle constructor called.");
    }

    public void honk() {
        System.out.println("Beep beep! (from Vehicle)");
    }
}

// ---------------------------------------------------------
// 2. Single Inheritance (Child class / Subclass)
// ---------------------------------------------------------
// The word "extends" means it inherits from Vehicle.
class Car extends Vehicle {
    String modelName = "Mustang"; // This is specific only to the Car
    
    public Car() {
        // Automatically calls super() which is the Vehicle's constructor
        System.out.println("2. Car constructor called.");
    }
}

// ---------------------------------------------------------
// 3. Hierarchical Inheritance (Car2 ALSO extends Vehicle)
// ---------------------------------------------------------
class Car2 extends Vehicle {
    String modelName = "Vellfire";
    
    // Field Hiding / Shadowing:
    // This "brand" variable hides the "brand" variable from the parent class.
    String brand = "Toyota";
    
    // Method Overriding:
    // We are providing a specific behavior for the parent's honk() method.
    // The @Override annotation tells Java we intend to override a parent method.
    @Override
    public void honk() {
        System.out.println("Honk honk! (from Car2 - Vellfire)");
    }

    public void displayBrands() {
        System.out.println("My specific brand is: " + this.brand); // Refers to "Toyota"
        
        // The 'super' keyword is used to access the parent's hidden variable
        System.out.println("Parent's general brand is: " + super.brand); // Refers to "Ford"
    }
}

// ---------------------------------------------------------
// 4. Multilevel Inheritance (SportsCar extends Car, which extends Vehicle)
// ---------------------------------------------------------
class SportsCar extends Car {
    boolean hasTurbo = true;

    public SportsCar() {
        // Automatically calls super() which is the Car's constructor
        System.out.println("3. SportsCar constructor called.");
    }

    public void displayInfo() {
        // The 'super' keyword can also be used to call parent methods
        super.honk(); // Calls the inherited honk() from Vehicle
        
        System.out.println("Brand: " + this.brand); // Inherited from Vehicle via Car
        System.out.println("Model: " + this.modelName); // Inherited from Car
        System.out.println("Has Turbo: " + this.hasTurbo);
    }
}

public class InheritanceExample {
    public static void main(String[] args) {
        System.out.println("--- Single Inheritance & Constructor Chaining ---");
        // Creating a Car object triggers constructor chaining: Vehicle() -> Car()
        Car myCar = new Car();
        // 'myCar' can honk() and has a 'brand', inherited from the Vehicle parent!
        myCar.honk();
        System.out.println("I drive a " + myCar.brand + " " + myCar.modelName + "\n");

        System.out.println("--- Hierarchical Inheritance & Method Overriding ---");
        Car2 myFastCar = new Car2();
        // This will call the overridden honk() method in Car2 instead of Vehicle's honk()
        myFastCar.honk();
        // Demonstrating the 'super' keyword
        myFastCar.displayBrands();
        System.out.println("I drive a " + myFastCar.brand + " " + myFastCar.modelName + "\n");

        System.out.println("--- Multilevel Inheritance ---");
        // Creating a SportsCar triggers constructor chaining: Vehicle() -> Car() -> SportsCar()
        SportsCar mySportsCar = new SportsCar();
        // The SportsCar can access properties from both Car and Vehicle
        mySportsCar.displayInfo();
    }
}
