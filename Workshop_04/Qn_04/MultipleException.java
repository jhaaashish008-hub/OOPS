package Qn_04;

public class MultipleException {
	
	public static void main(String[] args) {
		
		try {
		
		//ArithmeticException
		int arException = 10/0;
		System.out.println(arException);
		
		//ArrayException
		int[] marks = {45, 78, 94, 76};
		System.out.println(marks[10]);
		
		//NullPointer Exception
		String name = null;
		System.out.println(name);
		
		
		}catch(ArithmeticException e) {
			System.out.println("Arthimetic Exception occured: " + e);
		}catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("Array Index OutOf BoundsException: " + e);
		}catch(NullPointerException e) {
			System.out.println("Null Pointer Exception: " + e);
		}
	}

}
