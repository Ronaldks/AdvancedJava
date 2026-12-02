package padipppack;

public class Threaddd implements Runnable {
	
	@Override
	public void run() {
		System.out.println("This is running inside a thread");
	}
	
	public static void main(String[] args) {
		
		Threaddd t=new Threaddd();
		Thread thr=new Thread(t);
		thr.start();
		System.out.println("Running outside");
		
		
	}
}
