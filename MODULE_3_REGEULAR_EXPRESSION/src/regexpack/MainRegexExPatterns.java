package regexpack;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MainRegexExPatterns {

	public static void main(String[] args) {
		
		boolean flagOne=Pattern.matches("cat|dog", "cat");
		boolean flagTwo=Pattern.matches("cow|dog", "caw");
		
		String pattern=".*park.*";
		String content="this is neha from teechnopark";
		boolean flagThree=Pattern.matches(pattern, content);
		
		String patternOne="^Hello";
		boolean flagFour=Pattern.matches(patternOne,"Hello Wolrd");

		
		
		System.out.println(flagOne);
		System.out.println(flagTwo);
		System.out.println(flagThree);
		System.out.println(flagFour);
		
		System.out.println("metacharects d....");
		
		System.out.println(Pattern.matches("\\d","a" ));
		System.out.println(Pattern.matches("\\d","1" ));
		
		System.out.println("metacharects D....");
		
		System.out.println(Pattern.matches("\\D","1"));
		System.out.println(Pattern.matches("\\D","m"));
		
		
		System.out.println(Pattern.matches("[abc]","a"));
		System.out.println(Pattern.matches("\\d+","1234"));
		System.out.println(Pattern.matches("\\d{10}","1234567890"));
		System.out.println(Pattern.matches("\\d[3,]","11"));
		System.out.println(Pattern.matches("\\d[2,10]","11"));
		System.out.println(Pattern.matches("\\d[2,10]","11"));
		
		
		Matcher match=Pattern.compile("\\d+").matcher("\"The price is 120 after offer it will be 80");
		
		while(match.find()){
			
			System.out.println("Match found: "+match.group());
		}




		
		

	}

}
