package Qn_06;
import java.util.Scanner;

public class CustomException {
	
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int num = input.nextInt();
		
		try {
			if (num < 0) {
				throw new NegativeNumberException("Negative number is not allowed.");
			}else {
				System.out.println("Number is: " + num);
			}
			
		}catch(NegativeNumberException e) {
			
			System.out.println("Custom Exception is : " + e);
		}
		input.close();
	}

}
