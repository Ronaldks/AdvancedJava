package threadpack;

class ThreadKochi extends Thread{
	public void run() {
		while(true) {
			System.out.println("Kochi");
			try {
				Thread.sleep(500);
			}catch(InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}

class ThreadLuminar extends Thread{
	public void run() {
		while(true) {
			System.out.println("Luminar");
			try {
				Thread.sleep(500);
			}catch(InterruptedException e) {
				e.printStackTrace();
			}
		}
	}
}



public class LuminarKochiThread {

	public static void main(String[] args) {
		
		ThreadLuminar l1=new ThreadLuminar();
		ThreadKochi k1=new ThreadKochi();
		
		l1.start();
		k1.start();
		
	}

}
