package stringpack;

import java.util.StringTokenizer;

public class StringToken {

	public static void main(String[] args) {

		StringTokenizer st=new StringTokenizer("Luminar Technolab Kochi"," ");
		
//		 while(st.hasMoreElements()) {
//			 System.out.println(st.nextElement());
//		 }
		
//		while(st.hasMoreTokens()) {
//			System.out.println(st.nextToken());
//		}
		
		while(st.hasMoreTokens()) {
			System.out.println(st.nextToken(" "));
			//System.out.println(st.countTokens());
		}
		
	}

}
