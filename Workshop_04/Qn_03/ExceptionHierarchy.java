package Qn_03;


public class ExceptionHierarchy {

    public static void main(String[] args) {

        // 1. Throwable is the root class
        // It has two main subclasses: Error and Exception

        // 2. Example of Checked Exception
        try {
            Thread.sleep(1000);
            System.out.println("Checked Exception Example");
        }
        catch (InterruptedException e) {
            System.out.println(e);
        }

        // 3. Example of Unchecked Exception
        try {
            int result = 10 / 0;
        }
        catch (ArithmeticException e) {
            System.out.println("ArithmeticException: " + e);
        }

        // 4. Example of Error
        try {
            recursiveMethod();
        }
        catch (StackOverflowError e) {
            System.out.println("StackOverflowError: " + e);
        }
    }

    // Recursive method to demonstrate StackOverflowError
    static void recursiveMethod() {
        recursiveMethod();
    }
}
