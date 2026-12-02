package regexpack;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Validations {

	public static void main(String[] args) {
		
		System.out.println("=====Email Validation=====");
		
		String pattern="^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
		
		String email="ksronald718@gmail.com";
		
		System.out.println(Pattern.matches(pattern, email));
		
		
		System.out.println("====MObile number validation====");
		
		String phPattern="^[6-9]\\d{9}$";
		String phone="9656690118";
		
		System.out.println(Pattern.matches(phPattern, phone));
		
		
		System.out.println("====password strength validation: 1 uppercase, 1 lowercase, 1 digit, 1 special and 8+char====");
		
		String passPattern="^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,}$";
		String password="Cambpel21@12";
		
		System.out.println(Pattern.matches(passPattern, password));
		
		System.out.println("====Date format Validation====");
		
		String datePattern ="^(0[1-9]|[12][0-9]|3[01])-(0[1-9]|1[0-2])-\\d{4}$";
		String date="24-09-2026";
		
		System.out.println(Pattern.matches(datePattern, date));
		
		
		System.out.println("===Extract all number from string===");
		
		String text="Hello world today is day 60 of my 100 days challenge ";
		Pattern patternn=Pattern.compile("\\d+");
		Matcher matcher=patternn.matcher(text);
		
		while(matcher.find()) {
			System.out.println(matcher.group());
		}
		
		System.out.println("====Finding all words starting with captial letters====");
		
		String sentence="Hello World how are You";
		
		Pattern patt=Pattern.compile("[A-Z][a-z]*");
		Matcher match=patt.matcher(sentence);
		
		while(match.find()) {
			System.out.println(match.group());
		}
		
		System.out.println("====Removing extra whitespaces====");
		String sent="Luminar     Techno    lab";
		String result=sent.replaceAll("\\s+", " ");
		System.out.println(sent);
		System.out.println(result);
		
		
		System.out.println("====IP address Validation====");
		String ipPattern="^(25[0-5]|2[0-4][0-9]|1[0-9]{2}|[1-9]?[0-9])\\." +
	               "(25[0-5]|2[0-4][0-9]|1[0-9]{2}|[1-9]?[0-9])\\." +
	               "(25[0-5]|2[0-4][0-9]|1[0-9]{2}|[1-9]?[0-9])\\." +
	               "(25[0-5]|2[0-4][0-9]|1[0-9]{2}|[1-9]?[0-9])$";
		String ipaddr="129.23.3.1";
		
		System.out.println(Pattern.matches(ipPattern, ipaddr));
		
		
		System.out.println("====Checking if string is numeric====");
		
		String numericRegex="\\d+";
		String number="12345";
		
		System.out.println(Pattern.matches(numericRegex, number));
		
		System.out.println("===Extracting domain from mail====");
		
		String gmail="ksronald718@gmail.com";
		
		Pattern mailPattern=Pattern.compile("@(.+)");
		
		Matcher matcherrr=mailPattern.matcher(gmail);
		
		if(matcherrr.find()) {
			System.out.println(matcherrr.group(1));
		}
		
		
		
		
	}

}
