package threadpack;

public class ThreadMethods extends Thread {
	
	@Override
	
	public void run() {
		System.out.println("Currently running thread is: "+Thread.currentThread().getName());
		System.out.println("Thread ID is: "+Thread.currentThread().getId());
		System.out.println("Thread priority is: "+Thread.currentThread().getPriority());
		
		try {
			Thread.sleep(1000);
		}catch(InterruptedException e) {
			System.out.println("Thread is Interuppted");
		}
	}

	public static void main(String[] args) throws InterruptedException {
		
		ThreadMethods tm=new ThreadMethods();
		tm.setName("MyThread 1");
		tm.setPriority(10);								//tm.setPriority(MAX_PRIORITY);
		System.out.println("before  start(): "+tm.getState());
		
		tm.start();
		System.out.println("After start(): "+tm.getState());
		
		System.out.println("Is Alive??: "+tm.isAlive());
		
		
//		try {
//		tm.join();
//		}catch(InterruptedException e) {
//			e.printStackTrace();
//		}
		tm.stop();
		System.out.println("After join: "+tm.getState());
		System.out.println("is Alive: "+tm.isAlive());
		
		
	}

}
