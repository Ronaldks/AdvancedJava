package serializationpack;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class SerializationDemo {

	public static void main(String[] args) {
		
		Employee emp=new Employee(101, "Anu", 35000);
		
//		serialization
//		convert the employee object into byte stream
//		and save it to employee.ser
		
		try(ObjectOutputStream out=new ObjectOutputStream(new FileOutputStream("employee.ser"))){
			out.writeObject(emp);  //write the obj in to file
			
			System.out.println(new java.io.File("employee.ser").getAbsolutePath());
			System.out.println("Serialization complete");
		}catch (IOException e) {
			e.printStackTrace();
		}
		
		//deserialization
		//Read the byte stream from employee.ser
		//and convert it back into an employee object
		
		try(ObjectInputStream in=new ObjectInputStream(new FileInputStream("employee.ser"))){
			Employee restoredEmp=(Employee) in.readObject();
			
			System.out.println("Deserialized Employee details: ");
			
			restoredEmp.display();
		}catch (IOException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
