package datainputpack;
import java.io.*;
//import java.io.ByteArrayOutputStream;

public class DataInputDemo {

	public static void main(String[] args) throws IOException {
		
		//create memory area to store bytes
		
		ByteArrayOutputStream memory=new ByteArrayOutputStream();
		
		//write primitive data into the memory
		
		DataOutputStream dos=new DataOutputStream(memory);
		
		dos.writeInt(100);
		dos.writeDouble(45.19);
		
		
		//convert the stored data into inputStream
		ByteArrayInputStream input=new ByteArrayInputStream(memory.toByteArray());
		
		
		//create DIS to read the data
		DataInputStream dis=new DataInputStream(input);
		
		int id=dis.readInt();
		double salary=dis.readDouble();
		
		System.out.println("ID: "+id);
		System.out.println("Salary: "+salary);
		
		dis.close();
		dos.close();
		
		
		
	}

}
