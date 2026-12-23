package Qn_11;

public class FinallyBlock {
	
	public static void main(String[] args) {
		
		try {
			int results = 90/0;
			System.out.println("Results: " + results);
		}catch(ArithmeticException e) {
			System.out.println("Exception is : " + e);
		}finally {
			System.out.println("It's a finally block.");
		}
	}

}
