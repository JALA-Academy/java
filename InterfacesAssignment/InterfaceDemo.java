package InterfacesAssignment;

/**
 * =========================================================
 * Assignment-10: Interfaces in Java
 * =========================================================
 */

public class InterfaceDemo implements
        InterfaceOne,
        InterfaceA,
        InterfaceB,
        ChildInterface,
        PublicInterface {

    // =====================================================
    // Question 1
    // =====================================================

    @Override
    public void display() {

        System.out.println(
                "Method implemented from InterfaceOne");
    }

    // =====================================================
    // Question 4 & 5
    // =====================================================

    @Override
    public void commonMethod() {

        System.out.println(
                "Common method from InterfaceA and InterfaceB");
    }

    // =====================================================
    // Question 7
    // =====================================================

    @Override
    public void parentMethod() {

        System.out.println(
                "Parent Interface Method");
    }

    @Override
    public void childMethod() {

        System.out.println(
                "Child Interface Method");
    }

    // =====================================================
    // Question 8
    // =====================================================

    @Override
    public void companyInfo() {

        System.out.println(
                "Company Information Method");
    }

    public static void main(String[] args) {

        // =================================================
        // 1. Interface with One Method
        // =================================================

        System.out.println(
                "===== 1. Single Method Interface =====");

        InterfaceDemo obj = new InterfaceDemo();

        obj.display();

        System.out.println();

        // =================================================
        // 2. Interface with Two Methods
        // =================================================

        /*
         * Java does NOT allow implementing only one
         * abstract method from an interface unless:
         *
         * 1. The class is declared abstract
         * OR
         * 2. One method is made default
         *
         * Therefore this question is not valid in Java.
         */

        System.out.println(
                "===== 2. Explanation =====");

        System.out.println(
                "A concrete class must implement all interface methods.");

        System.out.println();

        // =================================================
        // 3. Interface Reference
        // =================================================

        System.out.println(
                "===== 3. Interface Reference =====");

        InterfaceOne reference = new InterfaceDemo();

        reference.display();

        System.out.println();

        // =================================================
        // 4. Two Interfaces One Class
        // =================================================

        System.out.println(
                "===== 4. Multiple Interfaces =====");

        obj.commonMethod();

        System.out.println();

        // =================================================
        // 5. Same Method Signature
        // =================================================

        System.out.println(
                "===== 5. Same Method Signature =====");

        obj.commonMethod();

        System.out.println();

        // =================================================
        // 6. Default Method
        // =================================================

        System.out.println(
                "===== 6. Default Method =====");

        PartialInterface partial = new PartialInterface() {

            @Override
            public void show() {

                System.out.println(
                        "Abstract Method Implemented");
            }
        };

        partial.show();

        partial.display();

        System.out.println();

        // =================================================
        // 7. Interface Inheritance
        // =================================================

        System.out.println(
                "===== 7. Interface Inheritance =====");

        obj.parentMethod();

        obj.childMethod();

        System.out.println();

        // =================================================
        // 8. Public Interface Fields
        // =================================================

        System.out.println(
                "===== 8. Public Interface =====");

        System.out.println(
                "Company : " + COMPANY);

        System.out.println(
                "Year : " + YEAR);

        obj.companyInfo();

        System.out.println();

        // =================================================
        // 9. Private or Protected Interface
        // =================================================

        /*
         * Top-level interfaces cannot be
         * private or protected.
         *
         * Only nested interfaces can be private.
         */

        System.out.println(
                "===== 9. Explanation =====");

        System.out.println(
                "Top-level interfaces cannot be private or protected.");

        System.out.println();

        // =================================================
        // 10. Private/Public/Protected Fields
        // =================================================

        /*
         * Interface fields are always:
         *
         * public static final
         *
         * private and protected fields are
         * not allowed in interfaces.
         */

        System.out.println(
                "===== 10. Explanation =====");

        System.out.println(
                "Interface fields are implicitly public static final.");

        System.out.println();

        // =================================================
        // 11. Static Final Variable
        // =================================================

        System.out.println(
                "===== 11. Static Final Variable =====");

        System.out.println(
                "MAX_VALUE = "
                        + StaticFinalInterface.MAX_VALUE);
    }
}
