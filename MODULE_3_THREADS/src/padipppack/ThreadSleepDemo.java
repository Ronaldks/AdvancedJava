package padipppack;

class Luminar extends Thread {
	public void run() {
		while (true) {
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			System.out.println("Luminar");
		}
	}

}

class Technolab extends Thread{
	public void run() {
		while(true) {
			try {
				Thread.sleep(1000);
			}catch (InterruptedException e) {
				e.printStackTrace();
			}
			System.out.println("Technolab");
		}
	}
}



public class ThreadSleepDemo extends Thread {

	public static void main(String[] args) {
		
		Luminar l=new Luminar();
		Technolab t=new Technolab();
		l.start();
		t.start();

	}

}
