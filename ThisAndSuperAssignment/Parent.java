package ThisAndSuperAssignment;

/**
 * Parent Class
 */

public class Parent {

    String company = "Bright IT";
    int companyId = 1001;

    public Parent() {

        System.out.println("Parent Default Constructor");
    }

    public Parent(String message) {

        System.out.println("Parent Parameterized Constructor");
        System.out.println("Message: " + message);
    }
}
