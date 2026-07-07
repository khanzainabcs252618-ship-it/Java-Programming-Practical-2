package javaapplication8;

// Abstract class
abstract class Shape {

    // Abstract method
    abstract void draw();

    // Normal method
    void display() {
        System.out.println("This is a Shape.");
    }
}

// Child class
class Circle extends Shape {

    @Override
    void draw() {
        System.out.println("Drawing a Circle.");
    }
}

// Main class
public class JavaApplication8 {

    public static void main(String[] args) {

        Circle c = new Circle();

        c.display();
        c.draw();
    }
}