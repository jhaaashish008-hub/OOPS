package Qn_17;

public class ExceptionComparison {

    public static void checkAge(int age) throws InvalidAgeException {

        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or above.");
        }

        System.out.println("You are eligible.");
    }

    public static void main(String[] args) {

        // Checked Exception
        try {
            checkAge(16);
        }
        catch (InvalidAgeException e) {
            System.out.println("Checked Exception: " + e.getMessage());
        }

        // Unchecked Exception
        try {
            int result = 10 / 0;
        }
        catch (ArithmeticException e) {
            System.out.println("Unchecked Exception: " + e);
        }

        System.out.println("Program continues...");
    }
}
