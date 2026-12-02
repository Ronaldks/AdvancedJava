package padipppack;

import java.util.Scanner;
import java.util.HashMap;

public class HashMapProgram {
	public static void main(String[] args) {

		int idNumber;
		String name;
		char choice;

		HashMap<Integer, String> mapStudent = new HashMap<Integer, String>();

		boolean loopAgain = true;

		Scanner scan = new Scanner(System.in);

		do {
			System.out.println("Enter id number: ");
			idNumber = scan.nextInt();

			System.out.println("enter Name: ");
			name = scan.next();
			
			mapStudent.put(idNumber, name);

			System.out.println("Enter another student(y/n)");
			choice = scan.next().charAt(0);

			if ((choice == 'y') || (choice == 'Y')) {
				continue;
			} else {
				break;
			}

		} while (loopAgain);
		scan.close();
		
		System.out.println("\n------------------");
		System.out.println("The following students are in the database");
		System.out.println("ID"+ "Name");
		
		for(int id:mapStudent.keySet())
		{
			System.out.println(" "+id+" "+mapStudent.get(id));
		}
		System.out.println("\n--------------");
	}
}
