/**
 * =========================================================
 * Assignment-7: Inheritance & Runtime Polymorphism
 * =========================================================
 */

public class InheritanceDemo {

    public static void main(String[] args) {

        // =================================================
        // Object of Class A
        // =================================================

        System.out.println("===== Object of Class A =====");

        A objectA = new A();

        objectA.methodA1();
        objectA.methodA2();
        objectA.display();

        System.out.println("Variable : " + objectA.name);

        System.out.println("\n===================================\n");

        // =================================================
        // Object of Class B
        // =================================================

        System.out.println("===== Object of Class B =====");

        B objectB = new B();

        objectB.methodA1();
        objectB.methodA2();

        objectB.methodB1();
        objectB.methodB2();

        objectB.display();

        System.out.println("Variable : " + objectB.name);

        System.out.println("\n===================================\n");

        // =================================================
        // Object of Class C
        // =================================================

        System.out.println("===== Object of Class C =====");

        C objectC = new C();

        objectC.methodA1();
        objectC.methodA2();

        objectC.methodB1();
        objectC.methodB2();

        objectC.methodC1();
        objectC.methodC2();

        objectC.display();

        System.out.println("Variable : " + objectC.name);

        System.out.println("\n===================================\n");

        // =================================================
        // Runtime Polymorphism using Super Class Reference
        // =================================================

        System.out.println("===== Runtime Polymorphism =====");

        A reference;

        reference = new B();

        reference.display();

        reference = new C();

        reference.display();

        System.out.println("\n===================================\n");

        // =================================================
        // Runtime Polymorphism with Data Members
        // =================================================

        System.out.println("===== Polymorphism with Variables =====");

        A variableReference;

        variableReference = new B();

        System.out.println(variableReference.name);

        variableReference = new C();

        System.out.println(variableReference.name);

        /*
         * Important Observation:
         *
         * Methods -> Runtime Polymorphism
         * Variables -> Compile Time Binding
         *
         * Output will always be:
         * Class A Variable
         * Class A Variable
         */

        System.out.println("\n===================================\n");
    }
}