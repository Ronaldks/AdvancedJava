package stringpack;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileHandlingProgram {

	public static void main(String[] args){
		
		Path path=Path.of("HelloRonald.txt");
		

		
		try {
			Files.writeString(path, "Hello From Java!\nFile handling example");
			System.out.println("File written successfully");
			
			String content=Files.readString(path);
			System.out.println("File Content: ");
			System.out.println(content);
		}catch (IOException e) {
			System.out.println("File error: "+e.getMessage());
		}
	}

}
