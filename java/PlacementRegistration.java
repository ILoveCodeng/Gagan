import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Scanner;

class Student {
    String usn, name, branch;
    double cgpa;

    Student(String usn, String name, String branch, double cgpa) {
        this.usn = usn;
        this.name = name;
        this.branch = branch;
        this.cgpa = cgpa;
    }

    void display() {
        System.out.println("USN: " + usn + ", Name: " + name
                + ", Branch: " + branch + ", CGPA: " + cgpa);
    }
}

public class PlacementRegistration {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        HashMap<String, Student> studentMap = new HashMap<>();
        Scanner input = new Scanner(System.in);

        // Register students
        System.out.print("How many students to register? ");
        int count = Integer.parseInt(input.nextLine());

        for (int i = 0; i < count; i++) {
            System.out.println("\nEnter student " + (i + 1) + " details:");
            System.out.print("USN: ");
            String usn = input.nextLine();
            System.out.print("Name: ");
            String name = input.nextLine();
            System.out.print("Branch: ");
            String branch = input.nextLine();
            System.out.print("CGPA: ");
            double cgpa = Double.parseDouble(input.nextLine());

            Student student = new Student(usn, name, branch, cgpa);
            students.add(student);
            studentMap.put(usn, student);
            System.out.println("Student registered.");
        }

        // Search by USN
        System.out.print("\nEnter USN to search: ");
        String searchUsn = input.nextLine();
        Student found = studentMap.get(searchUsn);
        if (found != null) found.display();
        else System.out.println("Student not found.");

        // Remove by USN
        System.out.print("\nEnter USN to remove: ");
        String removeUsn = input.nextLine();
        Student removed = studentMap.remove(removeUsn);
        if (removed != null) {
            students.remove(removed);
            System.out.println("Student record removed.");
        } else {
            System.out.println("Student not found.");
        }

        // Display all records using an Iterator
        System.out.println("\nRegistered Students:");
        Iterator<Student> iterator = students.iterator();
        while (iterator.hasNext()) {
            iterator.next().display();
        }

        input.close();
    }
}
