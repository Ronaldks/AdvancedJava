package datainputpack;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class BufferReaderDemo {

	public static void main(String[] args) throws IOException {
		// connect the keyboard input to InputStreamReader

		InputStreamReader isr = new InputStreamReader(System.in);

		// wrap with bufferReader
		BufferedReader br = new BufferedReader(isr);

		System.out.println("Enter a name: ");
		String name=br.readLine();
		
		System.out.println("Enter age: ");
		int age=Integer.parseInt(br.readLine());
		
		System.out.println("Name: "+name);
		System.out.println("Age: "+age);
		
		br.close();
		isr.close();

	}

}
