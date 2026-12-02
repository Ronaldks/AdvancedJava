package padipppack;

class Lumiar extends Thread{
	public void run() {
		System.out.println("Luminar");
	}
}

class Technolabb extends Thread{
	public void run() {
		System.out.println("Technolab");
	}
}

class Kochi extends Thread{
	public void run() {
		System.out.println("Kochi");
	}
}


public class ThreadPriorityDemo {

	public static void main(String[] args) {
		Lumiar l=new Lumiar();
		Technolabb t=new Technolabb();
		Kochi k=new Kochi();
		
		t.setPriority(1);
		l.setPriority(5);
		k.setPriority(2);
		
		t.start();
		l.start();
		k.start();
		
		System.out.println(l.getPriority());
		System.out.println(t.getPriority());
		System.out.println(k.getPriority());

	}

}
