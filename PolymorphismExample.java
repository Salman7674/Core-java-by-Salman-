/**
 * What is Polymorphism?
 * "Poly" means many, and "morph" means forms. So it means "many forms".
 * 
 * Think of a "Play" button. 
 * If you press "Play" on a music app, it plays a song.
 * If you press "Play" on a video app, it plays a movie.
 * It's the same button (same name), but it does different things depending on what you are using.
 * 
 * In Java, it allows different objects to use methods with the same name, but 
 * they do their own specific behavior.
 */

class Animal {
    public void animalSound() {
        System.out.println("The animal makes a sound");
    }
}

class Pig extends Animal {
    // The Pig gives its own special meaning to the animalSound method
    public void animalSound() {
        System.out.println("The pig says: wee wee");
    }
}

class Dog extends Animal {
    // The Dog also gives its own special meaning to the animalSound method
    public void animalSound() {
        System.out.println("The dog says: bow wow");
    }
}

public class PolymorphismExample {
    public static void main(String[] args) {
        Animal myGenericAnimal = new Animal();
        Animal myPig = new Pig();
        Animal myDog = new Dog();

        // Even though we call the exact same method name on all of them,
        // they behave differently based on what kind of animal they actually are!
        myGenericAnimal.animalSound();
        myPig.animalSound();
        myDog.animalSound();
    }
}
