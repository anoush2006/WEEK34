import java.util.Scanner;

public class WEEK34 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int number;
        int sum = 0;
        int originalNumber;
        int digit;

        System.out.print("Enter a number: ");
        number = sc.nextInt();

        originalNumber = number; // store original number

        // loop until originalNumber becomes 0
        while (originalNumber != 0) {

            digit = originalNumber % 10; // get last digit

            sum = sum + (digit * digit * digit); // add cube of digit to sum

            originalNumber = originalNumber / 10; // remove last digit
        }

        // check if Armstrong or not
        if (sum == number) {
            System.out.println(number + " is an Armstrong number.");
        } else {
            System.out.println(number + " is not an Armstrong number.");
        }

        sc.close();
    }
}