/**
 * Class B extends A
 */

public class B extends A {

    // Instance Variable
    String name = "Class B Variable";

    // Specific Method 1
    public void methodB1() {

        System.out.println("Method B1");
    }

    // Specific Method 2
    public void methodB2() {

        System.out.println("Method B2");
    }

    // Overridden Method
    @Override
    public void display() {

        System.out.println("Display Method from Class B");
    }
}