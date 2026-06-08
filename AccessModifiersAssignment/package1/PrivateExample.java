package AccessModifiersAssignment.package1;

public class PrivateExample {

    private String name = "Private Field";

    private void display() {
        System.out.println("Private Method");
    }

    public static void main(String[] args) {

        PrivateExample obj = new PrivateExample();

        System.out.println(obj.name);

        obj.display();
    }
}
