class Employee {
    int empid;
    String name;

    public Employee(int empid, String name) {
        this.empid = empid;
        this.name = name;
    }

    public void display() {
        System.out.println("Employee ID : " + empid);
        System.out.println("Employee Name : " + name);
    }
}

class FullTimeEmployee extends Employee {
    double salary;

    public FullTimeEmployee(int empid, String name, double salary) {
        super(empid, name); // calling superclass constructor
        this.salary = salary;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Salary : " + salary);
    }
}

class PerformanceEmployee extends FullTimeEmployee {
    double rating;

    public PerformanceEmployee(int empid, String name, double salary, double rating) {
        super(empid, name, salary); // calling parent constructor
        this.rating = rating;
    }

    public void evaluatePerformance() {
        if (rating > 4) {
            System.out.println("Performance: Excellent Performer");
        } else if (rating > 3) {
            System.out.println("Performance: Good Performer");
        } else {
            System.out.println("Performance: Needs Improvement");
        }
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Rating : " + rating);
        evaluatePerformance();
    }
}

public class Emp {
    public static void main(String[] args) {
        PerformanceEmployee p = new PerformanceEmployee(101, "Sara", 40000, 4.5);
        p.display();
    }
}
