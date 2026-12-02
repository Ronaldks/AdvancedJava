package stringpack;

public class StringDemoProgram {

	public static void main(String[] args) {

		String s = new String("Java");
		String sOne = "Hello";
		String res = sOne.concat(s);
		
		s=s+"Programming";
		
		s.concat("World"); // does nothing
		
		s.concat(s);
		
		
		String result = s.concat(" World"); // create a new String result

		System.out.println(s+"Prograaing");
		System.out.println("s: " + s); // result=Java
		System.out.println("result:" + result); // result="Java World"
		System.out.println(sOne);
		System.out.println(res);

	}

}
