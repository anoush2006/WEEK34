import java.util.Scanner;

public class WEEK34 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int number;

        System.out.print("Enter a natural number: ");
        number = sc.nextInt();

        if (number <= 0) {
            System.out.println("Please enter a natural number greater than 0.");
        } 
        else {
            for (int i = 1; i <= number; i++) {

                if (i % 2 == 0) {
                    System.out.println(i + " is Even");
			} 
			}
				for (int j = 1; j <= number; j++) {

                if (j % 2 != 0) {
                    System.out.println(j + " is Odd");
                } 
                
                }

            
        }

        sc.close();
    }
}