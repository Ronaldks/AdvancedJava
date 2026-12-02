package padipppack;
import java.util.Collection;
import java.util.Iterator;
import java.util.HashSet;

public class HashSetExample {

	public static void main(String[] args) {
		
		HashSet<String> set=new HashSet<String>();
		
		set.add("java");
		set.add("sprng");
		set.add("jsp");
		
		System.out.println(set);
		
		Iterator<String> iter=set.iterator();
		
		while(iter.hasNext()) {
			System.out.println(iter.next());
		}
	}

}
