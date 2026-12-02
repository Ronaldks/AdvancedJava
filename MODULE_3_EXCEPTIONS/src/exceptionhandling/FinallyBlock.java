package exceptionhandling;

public class FinallyBlock {       

	public static void main(String[] args) {

//		int data;
//
//		try {
//			data = 25 / 25;  //program without exception
//			System.out.println(data);
//			System.out.println("helloooo");
//		} catch (Exception e) {
//			System.out.println("Exception handled" + e);
//		} finally {
//			System.out.println("Finally block is always executed!!!");
//		}
//		System.out.println("Rest of the code continues");
		
		
		int data;

		try {
			data = 25 / 0;  //program with exception
			System.out.println(data);
			System.out.println("helloooo");
		} catch (ArithmeticException e) {
			System.out.println("Exception handled: " + e);
		} finally {
			System.out.println("Finally block is always executed!!!");
		}
		System.out.println("Rest of the code continues");
		
		

	}

}
