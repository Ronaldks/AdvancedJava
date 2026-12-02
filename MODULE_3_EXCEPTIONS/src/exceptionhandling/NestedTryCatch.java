package exceptionhandling;

public class NestedTryCatch {

	public static void main(String[] args) {

		int data = 23;
		int arrr[] = new int[5];

		// outer try blockk
		try {
			// inner try block1
			try {
				System.out.println("going to divide by Zero");
				data = 39 / 0;
			} catch (ArithmeticException e) {
				System.out.println(e);
			}

			// inner try block2
			try {
				System.out.println("Going to resssign a value with index out of bound");
				arrr[6] = data;
			} catch (ArrayIndexOutOfBoundsException e) {
				System.out.println(e);
			}
		//outer catch block 	
		} catch (Exception e) {
			System.out.println("Handled the exception(outer catch)"); // no need for this
		}
		System.out.println("Rest of the code continues....");

	}

}
