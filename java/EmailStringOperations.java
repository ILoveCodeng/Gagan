import java.util.Scanner;

public class EmailStringOperations {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a student email address: ");
        String email = input.nextLine();
        String trimmedEmail = email.trim();

        System.out.println("Trimmed email: " + trimmedEmail);
        System.out.println("Length: " + trimmedEmail.length());

        int atIndex = trimmedEmail.indexOf('@');
        if (atIndex > 0 && atIndex == trimmedEmail.lastIndexOf('@')
                && atIndex < trimmedEmail.length() - 1) {
            String username = trimmedEmail.substring(0, atIndex);
            String domain = trimmedEmail.substring(atIndex + 1);

            System.out.println("Username: " + username);
            System.out.println("Domain: " + domain);
            System.out.println("Belongs to BMSCE: "
                    + domain.equalsIgnoreCase("bmsce.ac.in"));
        } else {
            System.out.println("The email address has an invalid format.");
        }

        String lowercaseEmail = trimmedEmail.toLowerCase();
        System.out.println("Lowercase email: " + lowercaseEmail);

        System.out.print("Enter a prefix to check: ");
        String prefix = input.nextLine();
        System.out.println(trimmedEmail.startsWith(prefix)
                ? "Email starts with the prefix."
                : "Email does not start with the prefix.");

        System.out.println("Ends with bmsce.ac.in: "
                + lowercaseEmail.endsWith("bmsce.ac.in"));

        System.out.println("Updated email: "
                + lowercaseEmail.replace("bmsce.ac.in", "cse.bmsce.ac.in"));

        System.out.print("Enter text to search for (such as cse or 2025): ");
        String searchText = input.nextLine();
        System.out.println(trimmedEmail.contains(searchText)
                ? "Email contains \"" + searchText + "\"."
                : "Email does not contain \"" + searchText + "\".");

        System.out.print("Enter another email address to compare: ");
        String secondEmail = input.nextLine().trim();
        System.out.println(trimmedEmail.equalsIgnoreCase(secondEmail)
                ? "The email addresses are identical, ignoring case."
                : "The email addresses are different.");

        input.close();
    }
}
