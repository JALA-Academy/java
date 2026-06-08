package InterfacesAssignment;

public interface PartialInterface {

    void show();

    default void display() {

        System.out.println("Default Method in Interface");
    }
}
