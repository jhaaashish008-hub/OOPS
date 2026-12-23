package Qn_20;


public class ExceptionChaining {

    static void divide() throws Exception {

        try {
            int result = 10 / 0;

        } catch (ArithmeticException e) {

            throw new Exception("Error occurred while dividing numbers", e);
        }
    }

    public static void main(String[] args) {

        try {
            divide();

        } catch (Exception e) {

            System.out.println("Exception: " + e.getMessage());

            System.out.println("Original Cause: " + e.getCause());
        }
    }
}
