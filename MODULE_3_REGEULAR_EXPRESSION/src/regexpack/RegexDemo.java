package regexpack;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexDemo {

	public static void main(String[] args) {
		
		String text="Date: 24-09-2026";
		String regex = "(\\d{2}-(\\d{2})-(\\d{4}))";
		Matcher matcher=Pattern.compile(regex).matcher(text);
		
		if(matcher.find()) {
			System.out.println(matcher.group());
			System.out.println(matcher.group(0));
			System.out.println(matcher.group(1));
			System.out.println(matcher.group(2));
			System.out.println(matcher.group(3));
		}
		
	}

}
