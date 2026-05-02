/* Give Method Overriding example */
class Animal {
    public void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    @Override
    public void sound() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animal {
    @Override
    public void sound() {
        System.out.println("Cat meows");
    }
}

public class OopsEighteen{
    public static void main(String[] args) {
        Animal a1 = new Dog(); // Runtime decides -> Dog's sound()
        Animal a2 = new Cat(); // Runtime decides -> Cat's sound()

        a1.sound(); // Output: Dog barks
        a2.sound(); // Output: Cat meows
    }
}
