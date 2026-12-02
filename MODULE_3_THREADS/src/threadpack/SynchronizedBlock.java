package threadpack;

class Tablee {
	 void printTable(int n) {
		System.out.println("Multiplication table of" + n);
		synchronized (this) {

			for (int i = 1; i <= 10; i++) {
				System.out.println(n * i);
				try {
					Thread.sleep(400);
				} catch (Exception e) {
					e.printStackTrace();

				}
			}
		}
		System.out.println("Thank Youu!!");
	}
}

class MyThread1 extends Thread {
	Tablee t;

	MyThread1(Tablee t) {
		this.t = t;
	}

	public void run() {
		t.printTable(5);
	}
}

class MyThread2 extends Thread {
	Tablee t;

	MyThread2(Tablee t) {
		this.t = t;
	}

	public void run() {
		t.printTable(100);
	}
}

public class SynchronizedBlock {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Tablee t1 = new Tablee();

		MyThread1 obj1 = new MyThread1(t1);
		MyThread2 obj2 = new MyThread2(t1);
		obj1.start();
		obj2.start();

	}

}
