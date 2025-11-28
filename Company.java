class Employee {
    String name;
    Employee(String name) {
        this.name=name;
        System.out.println("Employee constructor");
    }
    void display() { System.out.println("Employee: " + name); }
}
class Manager extends Employee {
    Manager(String name) {
        super(name);
        System.out.println("Manager constructor");
    }
    void display() { System.out.println("Manager: " + name); }
}
public class Company {
    public static void main(String[] args) {
        Manager m = new Manager("John");
        m.display();
    }
}
