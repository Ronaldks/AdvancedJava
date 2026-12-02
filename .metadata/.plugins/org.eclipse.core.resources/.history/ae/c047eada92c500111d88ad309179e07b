package stringpack;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileHandlingOldMethod {

	public static void main(String[] args) {
		
		try(FileWriter writer=new FileWriter("sample.txt")){
			writer.write("Hello from everyone");
			System.out.println("File written");
			
		}catch (IOException e) {
			System.out.println("Error: "+e.getMessage());
		}
		
		try(BufferedReader reader=new BufferedReader(new FileReader("sample.txt"))){
			String line;
			while((line=reader.readLine())!=null) {
				System.out.println(line);
			}
		}catch (IOException e) {
			System.out.println("Error: "+e.getMessage());
		}
		
		
	}

}
