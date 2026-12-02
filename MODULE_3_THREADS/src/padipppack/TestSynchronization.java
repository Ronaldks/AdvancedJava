package padipppack;

class Table{
	static synchronized void printTable(int n){
		System.out.println("Starting...");
		
			
		for(int i=1;i<=10;i++){
			System.out.println(n*i);
			try {
				Thread.sleep(500);
			}catch (InterruptedException e) {
				e.printStackTrace();
				}
			}
	
		System.out.println("Ending...");
	}
}

class MyThread1 extends Thread{
	Table t;
	MyThread1(Table t){
		this.t=t;
	}
	public void run() {
		t.printTable(5);
	}
}

class MyThread2 extends Thread{
	Table t;
	 MyThread2(Table t) {
		this.t=t;
	}
	 public void run() {
		 t.printTable(10);
	 }
}

public class TestSynchronization {

	public static void main(String[] args) {

		Table obj=new Table();
		
		MyThread1 t1=new MyThread1(obj);
		MyThread2 t2=new MyThread2(obj);
		
		t1.start();
		t2.start();
		
	}

}
