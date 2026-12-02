package mappack;
import java.util.HashMap;
import java.util.Scanner;

public class HashMapExample {

	public static void main(String[] args) {
		
		HashMap<Integer, String> mapStudent=new HashMap<Integer, String>();
		
		Scanner sc=new Scanner(System.in);
		
		String name;
		int idNo;
		char choice;
		boolean loopAgain=true;
		do {
			System.out.println("Enter idNumber: ");
			idNo=sc.nextInt();
			
			System.out.println("Enter Student Name: ");
			name=sc.next();
			
			mapStudent.put(idNo,name);
			
			System.out.println("Enter another Student:(Y/N)");
			choice=sc.next().charAt(0);
			
			if((choice=='Y')||(choice=='y')){
				continue;
			}else {
				break;
			}
		}while(loopAgain);
		
		sc.close();
		
		System.out.println("\n***********");
		System.out.println("The following student are in database");
		System.out.println(" ID "+" Name ");
		
		for(int id:mapStudent.keySet()) {  //keyset() used to get thr keys
			System.out.println(" "+id+ " "+mapStudent.get(id));  //get(id) used to get the values
		}
		System.out.println("\n================");
		
	}

}
