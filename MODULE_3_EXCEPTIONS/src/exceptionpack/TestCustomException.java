package exceptionpack;

class InvalidAgeException extends Exception {
	public InvalidAgeException(String s) {
		super(s);
	}
}

public class TestCustomException {

	public static void validate(int age) throws InvalidAgeException {
		if (age < 0) {
			throw new InvalidAgeException("Age cant be less than 0");
		} else {
			System.out.println("Age validation success: " + age);
		}
	}

	public static void main(String[] args) {

		try {
			validate(-3);
			System.out.println("Go to next steps!!!!!!!!!");
		} catch (InvalidAgeException IAE) {
			IAE.printStackTrace();
		}

		System.out.println("Thank you!!!!");

	}

}
