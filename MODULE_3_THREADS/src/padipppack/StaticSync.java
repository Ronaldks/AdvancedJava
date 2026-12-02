package padipppack;

class Tablez{
	synchronized static void prinTable(int n) {
		for(int i=1;i<=5;i++) {
			System.out.println(n*i);
			try {
				Thread.sleep(500);
			}catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}

class My1 extends Thread{
	public void run() {
		Tablez.prinTable(5);
	}
}

class My2 extends Thread{
	public void run() {
		Tablez.prinTable(10);
	}
}

public class StaticSync {

	public static void main(String[] args) {
		
		My1 t1=new My1();
		My2 t2=new  My2();
		
		t1.start();
		t2.start();
	}

}
