// Method Overriding Example in Java (Beginner)

// Parent Class
class Animal {

    void sound() {
        System.out.println("Animal makes a sound");
    }
}

// Child Class 1
class Dog extends Animal {

    // Overriding the sound() method
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

// Child Class 2
class Cat extends Animal {

    // Overriding the sound() method
    @Override
    void sound() {
        System.out.println("Cat meows");
    }
}

// Test Class
public class Test {

    public static void main(String[] args) {

        // Parent reference, parent object
        Animal a1 = new Animal();
        a1.sound();   // Output: Animal makes a sound

        // Parent reference, Dog object
        Dog a2 = new Dog();
        a2.sound();   // Output: Dog barks (runtime polymorphism)

        // Parent reference, Cat object
        Cat a3 = new Cat();
        a3.sound();   // Output: Cat meows
    }
}
