package Qn_09;
import java.util.Scanner;

public class ThrowKeyword {
	
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		System.out.print("Enter a number : ");
		int n = input.nextInt();
		
		try {
		if(n < 0 || n > 100) {
			throw new InvalidInput("You entered Invalid Input ");
		}else {
			System.out.println("Valid Input : " + n);
		}
		}catch(InvalidInput e) {
			System.out.println("Exception is : " + e);
		}
	}

}
