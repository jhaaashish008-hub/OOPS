package Qn_15;

public class PropagatedException {
	
	public void method1 () throws ArithmeticException{
		int result = 34/0;
		System.out.println(result);
	}
	
	public void method2() throws ArithmeticException{
		method1();
	}
	
	public void method3() throws ArithmeticException{
		method2();
	}
	
	public void method4() {
		try {
			method3();
		}catch(ArithmeticException e) {
			System.out.println("Propagation exception handled successfully. " + e);
		}
	}
	
	public static void main(String[] args) {
		
		PropagatedException pe = new PropagatedException();
		
		pe.method4();
	}

}
