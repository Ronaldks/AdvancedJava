package listpack;
import java.util.List;
import java.util.ArrayList;

public class StringBuilderMutableTest {

	public static void main(String[] args) {
		
		List<StringBuilder> lst=new ArrayList<StringBuilder>();
		
		lst.add(new StringBuilder("Lumianr"));
		lst.add(new StringBuilder("technolab"));
		lst.add(new StringBuilder("java"));
		
		System.out.println(lst);
		
		for(StringBuilder str:lst) {
			str.append("kochi");
		}
		System.out.println(lst);

	}

}
