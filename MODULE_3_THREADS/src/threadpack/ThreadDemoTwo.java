package threadpack;

public class ThreadDemoTwo implements Runnable {

	@Override
	public void run() {
		System.out.println("thread code working here!!!!" + Thread.currentThread().getId());

	}

	public static void main(String[] args) {

		ThreadDemoTwo tOne = new ThreadDemoTwo(); // while using runnable we need to create an object of Thread and pass
													// the object created in the main class to the Thread class as
													// Runnable only have run() method and it will not create a thread
													// object
		Thread t1 = new Thread(tOne);
		t1.start();

		ThreadDemoTwo tTwo = new ThreadDemoTwo();
		Thread t2 = new Thread(tTwo);
		t2.start();

	}

}
