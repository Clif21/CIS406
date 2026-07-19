package vacationDiary1;

import java.util.Scanner;

public class VacationDiary1 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Vacation Diary");
        System.out.println();

        // Get user input
        System.out.print("Enter Date Vacation Started (mm/dd/yyyy): ");
        String date = input.nextLine();

        System.out.print("Enter City Visited: ");
        String city = input.nextLine();

        System.out.print("Enter Country Visited: ");
        String country = input.nextLine();

        System.out.print("Enter number of days: ");
        int days = input.nextInt();

        input.nextLine(); // Clear the input buffer

        System.out.print("Enter Mode of Travel (car, airplane, ship, train, bus): ");
        String travel = input.nextLine();

        // Display trip details
        System.out.println();
        System.out.println("Details of your trip:");
        System.out.println("Date: " + date);
        System.out.println("City: " + city);
        System.out.println("Country: " + country);
        System.out.println("Number of Days: " + days);
        System.out.println("Traveled By: " + travel);
        System.out.println("Bye!!!");

        input.close();
    }
}
