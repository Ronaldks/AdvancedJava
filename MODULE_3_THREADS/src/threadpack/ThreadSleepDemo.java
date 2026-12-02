package threadpack;


public class ThreadSleepDemo extends Thread {
	public void run() {
		while(true) {
			System.out.println("Luminar");
			System.out.println("Kochi");
			try {
				Thread.sleep(500);
			}catch(InterruptedException e) {
				e.printStackTrace();
				
			}

		}
	}
	

	public static void main(String[] args) {
		
		ThreadSleepDemo d1=new ThreadSleepDemo();
		d1.start();
	}

}
