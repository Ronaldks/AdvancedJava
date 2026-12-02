package mappack;

import java.util.Hashtable;
import java.util.Map;
import java.util.Scanner;

class Book {

	String bookName;
	String authorName;
	float bookPrice;

	public Book(String bookName, String authorName, float bookPrice) {
		this.bookName = bookName;
		this.authorName = authorName;
		this.bookPrice = bookPrice;
	}

}

public class HashTableExample {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		int bookId;
		String bookName;
		String authorName;
		float bookPrice;
		char choice;
		
		Map<Integer, Book> map=new Hashtable<Integer, Book>();
		
		do {
			System.out.println("Enter Book Id: ");
			bookId=sc.nextInt();
			
			System.out.println("Enter Book Name: ");
			bookName=sc.next();
			
			System.out.println("Enter Author Name: ");
			authorName=sc.next();
			
			System.out.println("Enter Book Price: ");
			bookPrice=sc.nextFloat();
			
			map.put(bookId, new Book(bookName, authorName, bookPrice));
			
			System.out.println("Do you want to add more book to the database: (Y/N");
			choice=sc.next().charAt(0);
			

			
			if((choice=='Y') || (choice=='y')) {
				continue;
			}else {
				break;
			}
		}while(true);
		
		
		for(Map.Entry<Integer, Book> entry: map.entrySet()) {
			int key=entry.getKey();
			Book book=entry.getValue();
			System.out.println(key+" Details: ");
			System.out.println(book.bookName+ " "+book.authorName+" "+book.bookPrice);
			
		}
		
		
	}

}
