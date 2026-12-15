import java.util.Scanner;

enum Result {
    PASS, FAIL, ABSENT
}

class Student {
    String usn;
    String name;
    Integer marks; // Wrapper object

    Student(String usn, String name, int marks) {
        this.usn = usn;
        this.name = name;
        this.marks = marks; // Autoboxing: int to Integer
    }

    Result getResult() {
        int score = marks; // Unboxing: Integer to int

        if (score == -1)
            return Result.ABSENT;
        else if (score >= 40)
            return Result.PASS;
        else
            return Result.FAIL;
    }

    void display() {
        System.out.println("\nUSN: " + usn);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("Result: " + getResult());
    }
}

public class ExaminationResultDemo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter USN: ");
        String usn = input.nextLine();

        System.out.print("Enter name: ");
        String name = input.nextLine();

        System.out.print("Enter marks (-1 if absent): ");
        int marks = input.nextInt();

        Student student = new Student(usn, name, marks);
        student.display();

        input.close();
    }
}
