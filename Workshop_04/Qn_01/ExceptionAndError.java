package Qn_01;

public class ExceptionAndError {
	
	public static void recursive() {
		recursive();
	}
	
	public static void main(String[] args) {
		
		//Exception
		try {
			int result = 10/0;
			System.out.println(result);
		}catch(ArithmeticException e) {
			System.out.println("Exception occured: " + e);
		}
		
		//Error
		try {
			recursive();
		}catch(StackOverflowError e) {
			System.out.println("Error occure: "+ e);
		}
	}

}