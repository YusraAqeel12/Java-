class Students {
    // Instance Attributes
    // Instance Attributes --Attributes specific to the object of class

    String Name;
    int RollNumber;

    // Class Attribute (shared by all Students)
    static String Address = "Karachi";

    // Method to display student details
    // Instance Method Can access both instance variables and class variables directly.Belongs to an object
    public void displayInfo() {
        System.out.println("Name: " + Name + ", Roll No: " + RollNumber + ", Address: " + Address);
    }
}

public class Oops {
    public static void main(String[] args) {

        // First student
        Students stOne = new Students();
        stOne.Name = "Ali";
        stOne.RollNumber = 5;

        // Second student
        Students stTwo = new Students();
        stTwo.Name = "Sara";
        stTwo.RollNumber = 8;

        // Display details
        stOne.displayInfo();
        stTwo.displayInfo();

        // Change static variable (affects all objects)
        Students.Address = "Lahore";

        System.out.println("\nAfter changing static variable Address:\n");
        stOne.displayInfo();
        stTwo.displayInfo();
    }
}

