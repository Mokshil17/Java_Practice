class Animal {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    void sound() {
        System.out.println("Dog barks");
    }
    
    void fetch() {
        System.out.println("Dog fetches a ball");
    }
}

public class TypecastingExample {
    public static void main(String[] args) {
        Animal animal = new Dog();  // Upcasting
        animal.sound();  // Output: Dog barks (dynamic binding)
        // animal.fetch();  // Error: Cannot call subclass-specific methods
        // Downcasting
        if (animal instanceof Dog) {
            Dog dog = (Dog) animal;
            dog.fetch();  // Output: Dog fetches a ball
        }
    }
}

