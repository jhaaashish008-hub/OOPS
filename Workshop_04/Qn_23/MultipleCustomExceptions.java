package Qn_23;
import java.util.Scanner;

public class MultipleCustomExceptions {

	static void validate(int age, int marks)
            throws InvalidAgeException, InvalidMarksException {

        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or above!");
        }

        if (marks < 0 || marks > 100) {
            throw new InvalidMarksException("Marks must be between 0 and 100!");
        }

        System.out.println("Validation successful!");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter your age: ");
            int age = sc.nextInt();

            System.out.print("Enter your marks: ");
            int marks = sc.nextInt();

            validate(age, marks);

        } catch (InvalidAgeException e) {

            System.out.println("Age Error: " + e.getMessage());

        } catch (InvalidMarksException e) {

            System.out.println("Marks Error: " + e.getMessage());

        } finally {

            sc.close();
            System.out.println("Program execution completed.");
        }
    }
}
