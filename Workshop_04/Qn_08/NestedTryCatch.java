package Qn_08;

public class NestedTryCatch {
	
	public static void main(String[] args) {
	
	try {
		int result = 75/3;
		System.out.println("result : " + result);
		try {
			int[] marks = {34,87,98,67};
			System.out.println(marks[10]);
		}catch(ArrayIndexOutOfBoundsException m) {
			System.out.println("Array IndexO utOf Bounds Exception : " + m);
		}
		
	}catch(ArithmeticException e){
		System.out.println("Arithmetic exception:" + e);
		
	}
}

}

