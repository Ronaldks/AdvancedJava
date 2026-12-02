package threadpack;

 class Table{
synchronized void printTable(int n) {
		for(int i=1;i<=10;i++) {
			System.out.println(n*i);
			try {
				Thread.sleep(400);
			} catch(Exception e) {
				e.printStackTrace();
				
			}
		}
	}
}

class MyThreadOne extends Thread{
	Table t;
	
	MyThreadOne(Table t){
		this.t=t;
	}
	
	public void run() {
		t.printTable(5);
	}
}

class MyThreadTwo extends Thread{
	Table t;
	
	MyThreadTwo(Table t){
		this.t=t;
	}
	
	public void run() {
		t.printTable(100);
	}
}




public class TestSynchronization {

	public static void main(String[] args) {
		
		Table t1=new Table();
		
		MyThreadOne obj1 =new MyThreadOne(t1);
		MyThreadTwo obj2=new MyThreadTwo(t1);
		obj1.start();
		obj2.start();
		
		

		
	
		
	}

}
