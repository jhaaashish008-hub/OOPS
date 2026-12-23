package Qn_16;

public class ReThrowException {
	
	public static void calculate() {
		try {
			int result = 90/0;
			System.out.println(result);
		}catch(ArithmeticException e){
			System.out.println("Exception thrown successfully.");
			throw e;
		}
	}
	
	public static void main(String[] args) {
		
		try {
			calculate();
		}catch(ArithmeticException e) {
			System.out.println("Exception handled successfully in main method. ");
		}
	}

}
