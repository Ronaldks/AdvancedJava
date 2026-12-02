package exceptionhandling;

import java.util.Scanner;

public class LoginValidation {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String[] usernames= {"jithu","campbbel","ronald"};
		String[] passwords= {"jithu123","campbel123","ronald123"};
		
		//int i=1;
		try {
			//while(i<=5) {
			
			System.out.println("Enter login position: ");
			int position=sc.nextInt();
			//if(position<3) {
				System.out.println("Username: "+usernames[position]);
				System.out.println("Passsword: "+passwords[position]);
				//}	
			//}
}catch(ArrayIndexOutOfBoundsException e) {
	System.out.println("Invalid Login Position: "+e);
}finally {
	System.out.println("Login process completed");
}

}

}
