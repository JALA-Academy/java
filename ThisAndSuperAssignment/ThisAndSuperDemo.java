package ThisAndSuperAssignment;

/**
 * =========================================================
 * Assignment-11: this and super
 * =========================================================
 */

public class ThisAndSuperDemo {

    public static void main(String[] args) {

        Child child = new Child();

        System.out.println(
                "\n===================================\n");

        // =================================================
        // 1. Current Class Fields
        // =================================================

        System.out.println(
                "1. Current Class Fields");

        child.printCurrentClassFields();

        System.out.println(
                "\n===================================\n");

        // =================================================
        // 2. Parent Class Fields
        // =================================================

        System.out.println(
                "2. Parent Class Fields");

        child.printParentFields();

        System.out.println(
                "\n===================================\n");

        // =================================================
        // 3,4,5 Constructor Chaining
        // =================================================

        System.out.println(
                "3,4,5 Constructor Chaining Demonstrated Above");

        System.out.println(
                "\n===================================\n");

        // =================================================
        // 6. this and super in Methods
        // =================================================

        System.out.println(
                "6. this and super in Methods");

        child.demonstrateThisAndSuperInMethod();

        System.out.println(
                "\n===================================\n");
    }
}
