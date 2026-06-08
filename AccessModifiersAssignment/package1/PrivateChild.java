package AccessModifiersAssignment.package1;

public class PrivateChild extends PrivateExample {

    public void testAccess() {

        /*
         * The following statements will cause
         * compilation errors because private
         * members are accessible only within
         * their own class.
         */

        // System.out.println(name);
        // display();

        System.out.println(
                "Private members cannot be accessed in subclass.");
    }
}