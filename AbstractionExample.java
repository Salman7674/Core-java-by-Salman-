/**
 * What is Abstraction?
 * Think of a TV remote control. When you want to watch a channel, you just press a button.
 * You don't need to know how the wires and batteries inside work to send a signal to the TV.
 * The complex inside stuff is hidden from you. You only see what you need to use (the buttons).
 * 
 * In Java, we can hide the complicated background details and only show the 
 * essential things to the user using "abstract" classes.
 */

// We use the word "abstract". This means this class is just an idea or a blueprint.
// We cannot create an object directly out of this.
abstract class CoffeeMachine {
    // An abstract method. It has no body! It just says "this machine MUST brew coffee", 
    // but leaves the "how" for later.
    public abstract void brewCoffee();

    // A normal method. This is the simple button the user sees.
    public void turnOn() {
        System.out.println("Turning on the machine... warming up.");
    }
}

// Now we create a real, working machine that follows the blueprint
class EspressoMachine extends CoffeeMachine {
    // Here we actually write the complicated code for brewing coffee
    public void brewCoffee() {
        System.out.println("Grinding beans... pushing hot water... Espresso is ready!");
    }
}

public class AbstractionExample {
    public static void main(String[] args) {
        // We create our specific Espresso machine
        EspressoMachine myMachine = new EspressoMachine();

        // The user just turns it on and asks it to brew. 
        // They don't need to worry about the grinding and heating details!
        myMachine.turnOn();
        myMachine.brewCoffee();
    }
}
