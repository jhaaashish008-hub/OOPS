package Qn_07;

public class MultipleCatch {
	
	
	
	public static void main(String[] args) {
		
		int a = 34;
		int b = 0;
		
		try {
			
			int result = a/b;
			System.out.println("Result is " + result);
			
			int[] arr = {1,3,5,6};
			System.out.println(arr[6]);
			
			String name = null;
			System.out.println("My name is " + name.toString());
			
			
		}catch(ArithmeticException e){
			System.out.println("Arithmetic Exception is " + e);
		}catch(IndexOutOfBoundsException e) {
			System.out.println("Index Out of Bound Exception is "+ e);
		}catch(NullPointerException e) {
			System.out.println("Null pointer Exception is " + e);
		}
			
		
	}

}
