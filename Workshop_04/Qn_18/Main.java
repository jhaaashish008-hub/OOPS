package Qn_18;

public class Main {
	
	static void checkAge() throws InvalidAgeException{
		int age = 15;
		if(age < 18) {
			throw new InvalidAgeException("Try again LAter");
		}else {
			System.out.println("Age is " + age);
		}
		
	}
	
	public static void main(String[] args) {
		
		try {
			checkAge();
		}catch(InvalidAgeException e) {
			System.out.println("Your Exception is " + e);
		}
	}

}
