package Qn_25;

public class ThrowThrowsDifference {

	static void checkAge(int age) {

        if (age < 18) {
            throw new ArithmeticException("Age must be 18 or above!");
        }

        System.out.println("Age is valid.");
    }

    
    static void register(int age) throws ArithmeticException {

        checkAge(age);

        System.out.println("Registration successful.");
    }

    public static void main(String[] args) {

        try {

            register(16);

        } catch (ArithmeticException e) {

            System.out.println("Exception caught: " + e.getMessage());

        }

        System.out.println("Program continues normally.");
    }
}
