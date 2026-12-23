package Qn_02;

public class ExceptionArithmetic {
	
	public static void main(String[] args) {
		
		try {
			int result = 33/0;
			System.out.println(result);
		}catch(ArithmeticException e) {
			System.out.println("Arithmetic Exception Occured: " + e);
		}
	}

}
