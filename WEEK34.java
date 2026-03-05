import java.util.Scanner;

public class WEEK34 {
    public static void main(String[] args) {
        // Create a Scanner object to get input from the user
        Scanner scanner = new Scanner(System.in);

        // Prompt the user to enter their age
        System.out.print("Please enter your age: ");

        // Read the integer input from the user and store it in the age variable
        int age = scanner.nextInt();

        // Check if the age is 18 or greater using an if-else statement
        if (age >= 18) {
            System.out.println("The person can vote.");
        } else {
            System.out.println("The person cannot vote.");
        }

        // Close the scanner
        scanner.close();
    }
}
