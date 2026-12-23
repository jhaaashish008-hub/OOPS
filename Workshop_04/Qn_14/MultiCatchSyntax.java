package Qn_14;

public class MultiCatchSyntax {
	
	public static void main(String[] args) {
		
		try {
			int result = 32/0;
			System.out.println(result);
	
			int[] marks = {45,67,89,32};
			System.out.println(marks[12]);
			
			
		
		}catch(ArithmeticException | ArrayIndexOutOfBoundsException e) {
			System.out.println("Exception is : " + e);
	}
	}

}
