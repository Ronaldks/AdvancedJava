package threadpack;

public class ThreadDemo extends Thread {
	@Override
	public void run() {
		System.out.println(Thread.currentThread().getName());
		System.out.println("Thread code working here!!!");
	}

	public static void main(String[] args) {
		
		ThreadDemo t1=new ThreadDemo();
		t1.start();  //jvm create or start new thread-run() 
		

		ThreadDemo t2=new ThreadDemo();
		t2.start();
		
		System.out.println("This code working outside the thread");

	}

}
