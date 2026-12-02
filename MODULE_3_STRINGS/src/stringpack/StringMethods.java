package stringpack;

public class StringMethods {

	public static void main(String[] args) {
		
		String sOne="Hello";
		String sTwo="Hello";
		String sFive="hello";
		String sThree=new String("Hello");
		String sFour=new String("Hello");
		String sSix="where is my chocolate. where is my car";
		String sSeven=new String(" java");
		//string comparison
		
		System.out.println(sOne==sTwo);  //true        //"==" operator checks where the string is stored
		System.out.println(sOne==sThree);  // false
		System.out.println(sOne==sFour); //false
		System.out.println(sOne==sFive); //false
		
		System.out.println(sOne.equals(sTwo));  //true                    //check the content in the strings
		System.out.println(sOne.equals(sThree)); // true
		System.out.println(sOne.equals(sFour)); // true
		System.out.println(sOne.equals(sFive));  //false
		
		System.out.println(sOne.compareTo(sTwo));      //0                          //check the ascii value difference
		System.out.println(sOne.compareTo(sThree));      //0
		System.out.println(sOne.compareTo(sFour));      //0
		System.out.println(sOne.compareTo(sFive));       //0
		
		System.out.println(sOne.charAt(1));    //return character at the specified index
		System.out.println(sOne.compareToIgnoreCase(sFive));  //compare by ignoring the case sensitivity
		System.out.println(sOne.contains("o"));  // check if the string contain the specified thing
		System.out.println(sOne.lastIndexOf('l'));     //return the last index of the shpecified charecter
		System.out.println(sTwo.length());           //return the length of the string
		System.out.println(sTwo.replace("H", "p"));   //replace the specified charecters or word
		System.out.println(sOne.startsWith("H"));           //check if the string starts with specified charecter or word
		
		
		
		System.out.println("================================");
		String[] aftersplit=sSix.split(" ");
		
		for(String s: aftersplit) {
			System.out.print(s+", ");
		}
		
		System.out.println("========================");
		
		
		System.out.println(sSix.substring(5));       //return subsequence of the string form the specified index
		System.out.println(sSix.substring(6, 15));  //return the substring form start index to end index
		
		System.out.println("sSeven length before trim method: "+sSeven.length());
		
		sSeven=sSeven.trim();       //removes the whitespaces
		System.out.println("sSeven length after trim method: "+sSeven.length());
		
		System.out.println(sOne.endsWith("o"));
		
		
		
		int a=10;
		String s=String.valueOf(a);      //valueof is used to covert the datatype to string like int char bool or anything into string
		System.out.println(s+10);
		//toString() is used in case of objects to convert to string
		//valueOf() is used in case of primitive datatypes to convert it into string
		
		
		
		

	}

}
