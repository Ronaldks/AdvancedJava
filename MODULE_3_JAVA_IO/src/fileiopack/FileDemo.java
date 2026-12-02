package fileiopack;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;

public class FileDemo {

	public static void main(String[] args) throws IOException {
		// TO write data to the .txt file

		String path = "D:\\Java_spring_Ronald\\Softwares\\WORKSPACE\\javaio\\Student.txt";
		FileWriter writer = new FileWriter(path,true);
		writer.write("Hello World Everyone by Luminar technolab \n");
		writer.close();

		BufferedReader reader = new BufferedReader(new FileReader(path));
		String data = "";
		String line;
		while ((line = reader.readLine()) != null) {
			data += line + "\n";

		}
		reader.close();

		System.out.println(data);

//		File file = new File("D:\\Java_spring_Ronald\\Softwares\\WORKSPACE\\javaio\\StudentCopy.txt");
//		file.createNewFile();
//		try (FileWriter wr = new FileWriter(file)) {
//			wr.write(data.toString());
//			System.out.println("Data copied");
//		} catch (IOException e) {
//			e.printStackTrace();
//		}

	}

}
