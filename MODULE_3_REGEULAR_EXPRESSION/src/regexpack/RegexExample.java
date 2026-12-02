package regexpack;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegexExample {

	public static void main(String[] args) {
		
		//1st way 
		
		Pattern pattern=Pattern.compile(".s");   //represent a single cgarecter
		Matcher matcher=pattern.matcher("as");
		
		boolean flagFirst=matcher.matches();
		
		//2nd way
		
		boolean flagSecond=Pattern.compile(".s").matcher("as").matches();
		
		//3rd way
		
		boolean flagThird=Pattern.matches(".s", "as");
		
		
		System.out.println(flagFirst+" "+flagSecond+" "+flagThird);
		
		

	}

}
