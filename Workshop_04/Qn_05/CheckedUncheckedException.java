package Qn_05;
import java.io.*;

public class CheckedUncheckedException {
	
	public static void main(String[] args) {
		
		
		//checked Exception
		 try {
	            FileReader file = new FileReader("abc.txt");
	            System.out.println("File opened successfully");
	        }
	        catch (FileNotFoundException e) {
	            System.out.println("File not found!");
	        }
		 
		 //Unchecked Exception
		 try {
			 int result = 10/0;
			 System.out.println(result);
		 }catch(ArithmeticException e) {
			 System.out.println("Unchecked Errror: " + e);
		 }
	}

}
