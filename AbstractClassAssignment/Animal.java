/**
 * =========================================================
 * Abstract Class
 * =========================================================
 */

public abstract class Animal {

    // Abstract Method
    public abstract void makeSound();

    // Non-Abstract Method
    public void sleep() {

        System.out.println("Animal is sleeping.");
    }

    // Another Non-Abstract Method
    public void eat() {

        System.out.println("Animal is eating.");
    }
}