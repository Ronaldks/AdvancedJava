package exceptionpack;

import java.util.Scanner;

class LoginException extends Exception {
	public LoginException(String s) {
		super(s);
	}
}

public class ValidatorException {

	Scanner sc = new Scanner(System.in);

	 String username = "Ronald123";
	String password="Rono12345";

	public void login() throws LoginException {
		System.out.println("Enter UserName: ");
		String uName = sc.next();
		System.out.println("Enter Password: ");
		String pass = sc.next();

		if (uName.equals(username)) {
			if (pass.equals(password)) {
				System.out.println("Login Credentials verified!!!");
			} else {
				throw new LoginException("Password not verifed");
			}
		} else {
			throw new LoginException("Incorrect Username ");

		}
	}

	public static void main(String[] args) {
		//Scanner sc = new Scanner(System.in);
		ValidatorException ve=new ValidatorException();

		
		try {
			
			ve.login();
			
			
		}catch(LoginException LE){
			LE.printStackTrace();
		}
		
		System.out.println("Thank You!!!!");

	}

}
