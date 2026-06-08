package AccessModifiersAssignment.package2;

import AccessModifiersAssignment.package1.ProtectedExample;

public class ProtectedDifferentPackageDemo {

    public static void main(String[] args) {

        ProtectedExample obj = new ProtectedExample();

        /*
         * These statements will NOT compile.
         * Protected members cannot be accessed
         * through object reference outside package.
         */

        // System.out.println(obj.department);
        // obj.showDepartment();

        System.out.println(
                "Protected members cannot be accessed "
                        + "directly from a non-child class "
                        + "in a different package.");
    }
}
