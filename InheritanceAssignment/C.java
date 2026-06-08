/**
 * Class C extends B
 */

public class C extends B {

    // Instance Variable
    String name = "Class C Variable";

    // Specific Method 1
    public void methodC1() {

        System.out.println("Method C1");
    }

    // Specific Method 2
    public void methodC2() {

        System.out.println("Method C2");
    }

    // Overridden Method
    @Override
    public void display() {

        System.out.println("Display Method from Class C");
    }
}