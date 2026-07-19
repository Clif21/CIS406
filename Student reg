package studentRegistration;

import java.util.Scanner;

public class StudentRegistration {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Ask for student's first name
        System.out.print("Enter your first name: ");
        String firstName = input.nextLine();

        // Ask for student's last name
        System.out.print("Enter your last name: ");
        String lastName = input.nextLine();

        // Ask for birth year
        System.out.print("Enter your birth year: ");
        int birthYear = input.nextInt();

        // Create full name
        String fullName = firstName + " " + lastName;

        // Create temporary password
        String password = firstName + "*" + birthYear;

        // Display registration information
        System.out.println("\nWelcome, " + fullName + "!");
        System.out.println("Your temporary password is: " + password);
        System.out.println("Registration complete.");

        input.close();
    }
}
