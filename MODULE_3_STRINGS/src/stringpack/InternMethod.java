package stringpack;

public class InternMethod {

	public static void main(String[] args) {
		
		String s1=new String("Luminar");  //crate a stirng obj in the heap
		String s2="Luminar";  //create a string in literal way in the string constant pool
		
		String s3=s1.intern();  //create  a string s3 which points to s2 in SCP  //intern method reprsent canonical(pooled) representation of string
		
		System.out.println(s3==s2);  //retrun true as s3 equals to s2
		
		
		
		
	}

}
