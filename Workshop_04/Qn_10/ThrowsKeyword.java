package Qn_10;

public class ThrowsKeyword {
	
	static void calculate() throws ArithmeticException{
		System.out.println("Using throws keyword in method called calculate.");
		throw new ArithmeticException("Try Again");
	}
	
	public static void main(String[] args) {
		
		try {
			calculate();
		}catch (ArithmeticException e) {
			System.out.println("Exception: " + e);
		}
	}

}
