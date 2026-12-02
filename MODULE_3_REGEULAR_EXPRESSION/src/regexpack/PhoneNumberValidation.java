package regexpack;

import java.util.regex.Pattern;

public class PhoneNumberValidation {

	public static void main(String[] args) {
		
		System.out.println(Pattern.matches("^[6-9]\\d{9}$", "9447615448"));
		
		System.out.println(Pattern.matches("^[6789][0-9]{9}", "9961123161"));
		
		System.out.println(Pattern.matches("[6789][0-9]{9}","998767543212"));

	}

}
