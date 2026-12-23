package Qn_12;

public class ReturnTrycatch {
	
	public static void main(String[] args) {
	try {
		int result = 10/0;
		System.out.println("Result is: " + result);
		return ;
	}catch(ArithmeticException e) {
		System.out.println("Exception is : " + e);
	}finally {
		System.out.println("This statement is inside finally block.");
}

}
}
