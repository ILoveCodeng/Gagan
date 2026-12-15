import java.util.Scanner;

class Student {
    String usn;
    String name;

    void acceptDetails(Scanner input) {
        System.out.print("Enter USN: ");
        usn = input.nextLine();

        System.out.print("Enter name: ");
        name = input.nextLine();
    }

    void displayDetails() {
        System.out.println("USN: " + usn);
        System.out.println("Name: " + name);
    }
}

public class StudentDemo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Student[] students = new Student[3];

        for (int i = 0; i < students.length; i++) {
            System.out.println("\nEnter details for student " + (i + 1));
            students[i] = new Student();
            students[i].acceptDetails(input);
        }

        System.out.println("\nStudent Details");
        for (Student student : students) {
            student.displayDetails();
            System.out.println();
        }

        input.close();
    }
}
