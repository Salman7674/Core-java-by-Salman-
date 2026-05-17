/**
 * What is Encapsulation?
 * Think of it like a medicine capsule. The medicine (data) is safe inside the shell.
 * Or think of a safe box. Your money (data) is locked inside. People can't just 
 * grab it. They have to use the official way (the password) to put money in or take it out.
 * 
 * In Java, we make our data "private" (locked) and provide "public" methods (the password) 
 * to use that data safely.
 */

class SafeBox {
    // PRIVATE: This means no one from outside can directly see or change the money.
    // It is locked inside the SafeBox.
    private int amountOfMoney = 0;

    // PUBLIC: This is the official way to add money. We can check things here before adding.
    public void deposit(int amount) {
        if (amount > 0) {
            amountOfMoney = amountOfMoney + amount;
            System.out.println("Added: $" + amount);
        } else {
            System.out.println("You can't add negative money!");
        }
    }

    // PUBLIC: This is the official way to see how much money we have.
    public int checkBalance() {
        return amountOfMoney;
    }
}

public class EncapsulationExample {
    public static void main(String[] args) {
        SafeBox mySafe = new SafeBox();
        
        // We can't do this: mySafe.amountOfMoney = 100; (It's private and hidden!)
        
        // Instead, we use the public methods provided:
        mySafe.deposit(100);
        mySafe.deposit(50);
        
        System.out.println("Current Balance is: $" + mySafe.checkBalance());
    }
}
