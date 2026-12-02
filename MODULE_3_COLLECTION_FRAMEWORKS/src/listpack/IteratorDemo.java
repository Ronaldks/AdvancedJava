package listpack;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
public class IteratorDemo {

	public static void main(String[] args) {
		
		List<String> names=new ArrayList<String>();
		
		names.add("ronald");
		names.add("jithu");
		names.add("campbel");
		
		Iterator<String> iterator=names.iterator();
		String name;
		
		while (iterator.hasNext()) {
			name = iterator.next();
			if(name.equals("jithu")) {
				iterator.remove();
			}
		}
			System.out.println(names);
			
		}

	}
