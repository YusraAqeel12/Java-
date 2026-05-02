/*Write a Java program where:
Create an abstract class called Vehicle with:
A field speed.
An abstract method drive().
A normal method stop() that prints "Vehicle stopped".
Create an interface called Fuel with:
A method refuel().
Create a subclass Car that:
Extends Vehicle.
Implements Fuel.
Provides implementation for drive() and refuel().
In the main method, create a Car object and call all the methods (drive(), stop(), refuel()).
*/

// Interface: a contract for "sound-making"
interface Sound {
    void makeSound();  // abstract by default
}

// Abstract Class: common properties for all animals
abstract class Animal {
    String name;

    Animal(String name) {
        this.name = name;
    }

    // Abstract method (must be implemented by subclasses)
    abstract void eat();

    // Normal method (shared by all animals)
    public void sleep() {
        System.out.println(name + " is sleeping...");
    }
}

// Dog class inherits Animal (abstract class) and implements Sound (interface)
class Dog extends Animal implements Sound {
    Dog(String name) {
        super(name);
    }

    // Must implement abstract method from Animal
    @Override
    void eat() {
        System.out.println(name + " eats bones.");
    }

    // Must implement method from Sound interface
    @Override
    public void makeSound() {
        System.out.println(name + " barks.");
    }
}

// Main class
public class OopsSeventeen {
    public static void main(String[] args) {
        Dog dog = new Dog("Tommy");

        dog.eat();        // From abstract class
        dog.sleep();      // From abstract class (normal method)
        dog.makeSound();  // From interface
    }
}
