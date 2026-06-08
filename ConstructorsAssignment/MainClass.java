package ConstructorsAssignment;

/**
 * =========================================================
 * Assignment-12: Constructors
 * =========================================================
 */

public class MainClass {

    public static void main(String[] args) {

        // =================================================
        // Question 1
        // =================================================

        System.out.println(
                "===== Question 1 =====");

        ConstructorDemo obj1 = new ConstructorDemo();

        ConstructorDemo obj2 = new ConstructorDemo("Alice");

        ConstructorDemo obj3 = new ConstructorDemo(
                "Bob",
                25);

        System.out.println(
                "\n===================================\n");

        // =================================================
        // Question 2
        // =================================================

        System.out.println(
                "===== Question 2 =====");

        Child child1 = new Child();

        System.out.println();

        Child child2 = new Child(
                "Hello Parent");

        System.out.println(
                "\n===================================\n");

        // =================================================
        // Question 3
        // =================================================

        System.out.println(
                "===== Question 3 =====");

        new AccessModifierConstructors();

        new AccessModifierConstructors(101);

        new AccessModifierConstructors("David");

        AccessModifierConstructors
                .createPrivateObject();

        System.out.println(
                "\n===================================\n");

        // =================================================
        // Question 4
        // =================================================

        /*
         * Invalid Java Question
         *
         * Constructors CANNOT have
         * return types.
         *
         * The following is NOT a constructor:
         *
         * public int Employee()
         *
         * It becomes a normal method.
         */

        System.out.println(
                "===== Question 4 =====");

        System.out.println(
                "Constructors cannot have return types.");

        System.out.println(
                "int ConstructorName() and "
                        + "String ConstructorName() "
                        + "are methods, not constructors.");

        System.out.println(
                "\n===================================\n");

        // =================================================
        // Question 5
        // =================================================

        System.out.println(
                "===== Question 5 =====");

        ConstructorDemo employee = new ConstructorDemo();

        /*
         * Constructors cannot be called
         * again using an existing object.
         *
         * employee.ConstructorDemo();
         *
         * This is invalid Java.
         */

        System.out.println(
                "A constructor executes only during object creation.");

        System.out.println(
                "To execute it again, create a new object.");

        employee = new ConstructorDemo();

        System.out.println(
                "\n===================================\n");
    }
}
