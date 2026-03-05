import java.util.Scanner;

public class WEEK34 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double total = 0.0;   // variable to store total sum
        double number;        // variable to store user input

        System.out.print("Enter a number (0 to stop): ");
        number = sc.nextDouble();

        while (number != 0) {        // loop until user enters 0
            total = total + number;  // add number to total

            System.out.print("Enter a number (0 to stop): ");
            number = sc.nextDouble();
        }

        System.out.println("Total sum = " + total);

        sc.close();
    }
}