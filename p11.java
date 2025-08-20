 class Employee {
    String firstName;
    String lastName;
    double monthlySalary;

    void init(String first, String last, double salary) {
        firstName = first;
        lastName = last;
        monthlySalary = salary;
    }

    void setSalary(double salary) {
        monthlySalary = salary;
    }

    void display() {
        System.out.println(firstName + " " + lastName + " : " + monthlySalary * 12);
    }
}

class EmployeeTest1 {
    public static void main(String[] args) {
        Employee e1 = new Employee();
        Employee e2 = new Employee();

        e1.init("John", "Doe", 3000);
        e2.init("Jane", "Smith", 4000);

        e1.display();
        e2.display();

        e1.setSalary(e1.monthlySalary * 1.1);
        e2.setSalary(e2.monthlySalary * 1.1);

        e1.display();
        e2.display();
    }
}
