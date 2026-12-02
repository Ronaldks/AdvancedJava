package exceptionpack;

public class TestThrow {

	public static void validate(int age) throws ArithmeticException {
		if (age < 18) {
			throw new ArithmeticException("Person is not eligible to vote");
		} else {
			System.out.println("Eligible to Vote!!!");
		}
	}

	public static void main(String[] args) {
		try {
			validate(16);

		} catch (ArithmeticException ae) {
			ae.printStackTrace();
		}
		System.out.println("Rest of the code!!!!!");

	}
}
