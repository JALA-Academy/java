package AccessModifiersAssignment.package1;

public class ProtectedSamePackageDemo {

    public static void main(String[] args) {

        ProtectedExample obj = new ProtectedExample();

        System.out.println(obj.department);

        obj.showDepartment();
    }
}
