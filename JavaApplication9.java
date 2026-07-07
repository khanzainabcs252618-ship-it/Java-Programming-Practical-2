package javaapplication9;

// Interface
interface Animal {

    void sound();

    void eat();
}

// Implementing the interface
class Dog implements Animal {

    @Override
    public void sound() {
        System.out.println("Dog barks.");
    }

    @Override
    public void eat() {
        System.out.println("Dog eats food.");
    }
}

// Main class
public class JavaApplication9 {

    public static void main(String[] args) {

        Dog d = new Dog();

        d.sound();
        d.eat();
    }
}