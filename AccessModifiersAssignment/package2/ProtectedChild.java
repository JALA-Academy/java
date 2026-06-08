package AccessModifiersAssignment.package2;

import AccessModifiersAssignment.package1.ProtectedExample;

public class ProtectedChild extends ProtectedExample {

    public void accessProtectedMembers() {

        System.out.println(department);

        showDepartment();
    }

    public static void main(String[] args) {

        ProtectedChild obj = new ProtectedChild();

        obj.accessProtectedMembers();
    }
}
