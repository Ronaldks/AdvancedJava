package exceptionpack;

public class ExceptionPropogation {

	void display() {
		int data;
		data = 50 / 0;
		System.out.println(data);
	}
	
	void print() {
		display();
	}
	
	void test() {
		try {
			print();
		} catch(Exception e) {
			System.out.println("Exception handled");
		}
	}

	public static void main(String[] args) {
		
		ExceptionPropogation ep=new ExceptionPropogation();
		ep.test();
		System.out.println("normal flow continues");
	}

}
