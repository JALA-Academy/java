package ConstructorsAssignment;

/**
 * =========================================================
 * Parent Class
 * =========================================================
 */

public class Parent {

    public Parent() {

        System.out.println(
                "Parent Default Constructor");
    }

    public Parent(String message) {

        System.out.println(
                "Parent Parameterized Constructor");

        System.out.println(
                "Message: " + message);
    }
}