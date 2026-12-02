package comparablepack;
import java.util.TreeSet;

public class RemoveSpecialCharecter {

	public static void main(String[] args) {
		
		String words=new String("The String, class is immutable: The String, is a final class. ");
		
		words=words.replaceAll("[^a-zA-Z0-9]", " ");
		
		
		System.out.println(words);
		
		String[] wordss=words.split("\\s+");
		
		
		TreeSet<String> set=new TreeSet<String>();
		
		for(String word:wordss) {
			
			set.add(word);
		}
		
		
		System.out.println(set);
		
		
		
		
	}

}
