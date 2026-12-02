package listpack;
import java.util.List;
import java.util.ArrayList;
public class ForEachImmutableTest {

	public static void main(String[] args) {
		
		List<String> lst=new ArrayList<String>();
		lst.add("luminar");
		lst.add("java");
		lst.add("technolab");
		System.out.println(lst);
		
		for(String str: lst) {
			//str+="kochi";
			str.concat("kochi");
		}
		
		System.out.println(lst);
		
		
	}

}
