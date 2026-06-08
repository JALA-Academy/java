package ConstructorsAssignment;

/**
 * =========================================================
 * Question 1
 * Default, One-Argument and Two-Argument Constructors
 * =========================================================
 */

public class ConstructorDemo {

    public ConstructorDemo() {

        System.out.println(
                "Default Constructor Called");
    }

    public ConstructorDemo(String name) {

        System.out.println(
                "One Argument Constructor Called");

        System.out.println(
                "Name: " + name);
    }

    public ConstructorDemo(String name, int age) {

        System.out.println(
                "Two Argument Constructor Called");

        System.out.println(
                "Name: " + name);

        System.out.println(
                "Age: " + age);
    }
}