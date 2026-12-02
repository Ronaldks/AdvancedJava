package threadpack;


class Tabletwoo {
	static synchronized void printTable(int n) {
		for (int i = 1; i <= 10; i++) {
			System.out.println(n * i);
			try {
				Thread.sleep(400);
			} catch (Exception e) {
				e.printStackTrace();

			}
		}
	}
}

class MyThreadOnee extends Thread {

	public void run() {
		Tabletwoo.printTable(5);
	}
}

class MyThreadTwoo extends Thread {
	public void run() {
		Tabletwoo.printTable(100);
	}
}


class MyThreadThree extends Thread{
	public void run() {
		Tabletwoo.printTable(2);
	}
}

class MyThreadFour extends Thread{
	public void run() {
		Tabletwoo.printTable(9);
	}
}



public class StaticSynchronization {

	public static void main(String[] args) {

		//Tabletwoo t1 = new Tabletwoo();
		
		MyThreadOnee o1=new MyThreadOnee();
		MyThreadTwoo o2=new MyThreadTwoo();
		MyThreadThree o3=new MyThreadThree();
		MyThreadFour o4=new MyThreadFour();
		o1.start();
		o2.start();
		o3.start();
		o4.start();
		
		

	}

}
