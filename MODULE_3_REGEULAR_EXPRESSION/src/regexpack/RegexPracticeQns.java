package regexpack;

import java.util.regex.Pattern;

public class RegexPracticeQns {

	public static void main(String[] args) {
		
		
		System.out.println(Pattern.matches("[a-zA-z0-9]{6}", "arun32"));
		
		System.out.println(Pattern.matches("[a-zA-Z0-9]{6}", "Jithugay23"));
		
		System.out.println(Pattern.matches("[a-zA-Z0-9]{6}","JAKU22"));
		
		System.out.println(Pattern.matches("[a-zA-Z0-9]{6}","JAK#2@"));

	}

}
