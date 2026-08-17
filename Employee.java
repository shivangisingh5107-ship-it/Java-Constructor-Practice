class Employee {
    int empId;
    String empName;
    double salary;

    // Constructor
    Employee(int empId, String empName, double salary) {
        this.empId = empId;
        this.empName = empName;
        this.salary = salary;
    }

    // Display employee details
    void display() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Employee Name: " + empName);
        System.out.println("Salary: " + salary);
        System.out.println();
    }

    public static void main(String[] args) {

        // Creating 2 employee objects
        Employee e1 = new Employee(101, "Shivangi", 50000);
        Employee e2 = new Employee(102, "Rahul", 60000);

        // Printing details
        e1.display();
        e2.display();
    }
}