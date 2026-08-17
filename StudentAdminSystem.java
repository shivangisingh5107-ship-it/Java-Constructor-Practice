class StudentAdminSystem {
    int studentId;
    String name;
    String branch;

    StudentAdminSystem(int studentId, String name, String branch) {
        this.studentId = studentId;
        this.name = name;
        this.branch = branch;
    }

    void display() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Branch: " + branch);
        System.out.println();
    }

    public static void main(String[] args) {
        StudentAdminSystem s1 =
            new StudentAdminSystem(101, "Shivangi", "CSE");

        StudentAdminSystem s2 =
            new StudentAdminSystem(102, "Rahul", "CSE");

        StudentAdminSystem s3 =
            new StudentAdminSystem(103, "Priya", "CSE");

        s1.display();
        s2.display();
        s3.display();
    }
}