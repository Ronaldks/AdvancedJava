package exceptionhandling;

public class TrywithMultipleCatch {

	public static void main(String[] args) {

		int ar[] = new int[5];

		try {
			ar[5] = 30 / 0;
		} catch (ArithmeticException ae) {
			System.out.println("Arithmetic exception occurs" + ae);
		} catch (ArrayIndexOutOfBoundsException AIe) {
			System.out.println("Array index out of bound exception occured" + AIe);
		} catch (Exception e) {
			System.out.println("Parent exception occured" + e);
		}
		System.out.println("Rest of the code continues!!!!");

	}

}
