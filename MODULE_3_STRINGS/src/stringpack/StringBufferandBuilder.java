package stringpack;


public class StringBufferandBuilder {

	public static void main(String[] args) {
		
		
		StringBuilder s1=new StringBuilder("Hello");
		s1.append("Luminar1234567890");
		s1.append("123456hhhhhhththththhtthth");
		System.out.println(s1.capacity());
		System.out.println(s1.codePointAt(1));
		System.out.println(s1);

		
		StringBuilder s2=new StringBuilder(10);  //definining size 10
		
	}

}

 
