import java.util.*;

public class lab3 {
    public static void main(String[] args) {

        // Question 4

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number ");
        int num = sc.nextInt();
        if (num % 2 == 0) {
            System.out.println("It is Even Number");
        } else if (num % 2 != 2) {
            System.out.println("Is it Odd number");

        }

        // Question 2

        System.out.println("Enter the Decimal number 1");
        double dec1 = sc.nextDouble();
        System.out.println("Enter the Decimal number 2");
        double dec2 = sc.nextDouble();
        System.out.println("Enter the Decimal number 3");
        double dec3 = sc.nextDouble();

        double result = 0;
        result = dec1 + dec2 + dec3;
        System.out.printf("The result of the sum of three decimal numbers are %.3f", result);
        System.out.println();

        // Question 3

        String str1 = "Naeem ";
        String str2 = " Abbas ";
        String str3 = " Shakiri";

        String fullName = str1 + str2 + str3;
        System.out.print(fullName);
        sc.close();
    }

}
