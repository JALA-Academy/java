package AccessModifiersAssignment.package2;

import AccessModifiersAssignment.package1.PublicExample;

public class PublicDifferentPackageDemo {

    public static void main(String[] args) {

        PublicExample obj = new PublicExample();

        System.out.println(obj.company);

        obj.displayCompany();
    }
}