import java.util.Scanner;

public class WEEK34 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input 3 numbers
        System.out.print("Enter first number: ");
        int num1 = scanner.nextInt();
        System.out.print("Enter second number: ");
        int num2 = scanner.nextInt();
        System.out.print("Enter third number: ");
        int num3 = scanner.nextInt();

        // Logic to check if first is smallest
        if (num1 <= num2 && num1 <= num3) {
            System.out.println("Is the first number the smallest? Yes");
        } else {
            System.out.println("Is the first number the smallest? No");
        }

        scanner.close();
    }
}
