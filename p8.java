import java.util.Scanner;

class Student {
    String studentName;
    String rollNo;
    int totalMarks;

    Student(String studentName, String rollNo, int totalMarks) {
        this.studentName = studentName;
        this.rollNo = rollNo;
        this.totalMarks = totalMarks;
    }

    void display() {
        System.out.println("Name: " + studentName);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Marks: " + totalMarks);
    }
}

class StudentData2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        String roll = sc.nextLine();
        int marks = sc.nextInt();
        Student s = new Student(name, roll, marks);
        s.display();
    }
}
