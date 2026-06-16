package OopsJava;

// Interface
interface G {
    void displayInfo();
}

// Abstract Class
abstract class Employee implements G {

    // Encapsulation
    private int id;
    private String name;

    // Constructor
    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    // Abstract Method
    abstract void work();

    // Method Overloading
    void display() {
        System.out.println("Employee Details");
    }

    void display(String department) {
        System.out.println("Department: " + department);
    }
}

// Inheritance + Method Overriding
class Developer extends Employee {

    Developer(int id, String name) {
        super(id, name);
    }

    // Overriding Abstract Method
    @Override
    void work() {
        System.out.println(getName() + " is developing software.");
    }

    // Interface Method Implementation
    @Override
    public void displayInfo() {
        System.out.println("ID: " + getId());
        System.out.println("Name: " + getName());
    }
}

public class OopsDemo {
    public static void main(String[] args) {

        // Polymorphism
        Employee emp = new Developer(101, "Aswin");

        // Abstract Method Call
        emp.work();

        // Method Overloading
        emp.display();
        emp.display("IT");

        // Encapsulation using Getters
        System.out.println("Employee ID: " + emp.getId());
        System.out.println("Employee Name: " + emp.getName());

        // Interface Reference
        G g = new Developer(102, "Kumar");
        g.displayInfo();
    }
}