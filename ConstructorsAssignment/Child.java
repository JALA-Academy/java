package ConstructorsAssignment;

/**
 * =========================================================
 * Question 2
 * Calling Parent Constructors
 * =========================================================
 */

public class Child extends Parent {

    public Child() {

        super();

        System.out.println(
                "Child Default Constructor");
    }

    public Child(String message) {

        super(message);

        System.out.println(
                "Child Parameterized Constructor");
    }
}
