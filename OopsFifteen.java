//Give Method overloading example

class MathOperations {
    // Overloaded methods
    public int add(int a, int b) {
        return a + b;
    }

    public double add(double a, double b) {
        return a + b;
    }

    public int add(int a, int b, int c) {
        return a + b + c;
    }
}

public class OopsFifteen {
    public static void main(String[] args) {
        MathOperations mo = new MathOperations();
        System.out.println(mo.add(2, 3));          // calls int add(int, int)
        System.out.println(mo.add(2.5, 3.5));      // calls double add(double, double)
        System.out.println(mo.add(1, 2, 3));       // calls int add(int, int, int)
    }
}
