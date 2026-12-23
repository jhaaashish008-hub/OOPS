package Qn_19;
import java.util.InputMismatchException;
import java.util.Scanner;

public class UserError {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter your age: ");
            int age = sc.nextInt();

            System.out.println("Your age is: " + age);

        } catch (InputMismatchException e) {

            System.out.println("Invalid input! Please enter a valid number.");

        } finally {
            sc.close();
            System.out.println("Program execution completed.");
        }
    }

}

