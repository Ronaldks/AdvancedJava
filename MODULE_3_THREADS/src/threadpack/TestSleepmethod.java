package threadpack;

public class TestSleepmethod extends Thread {
	
	public void run() {
		for(int i=1;i<5;i++) {
			try {
				Thread.sleep(500);
			}catch(InterruptedException e) {
				e.printStackTrace();
			}
			System.out.println(i);
		}
	}

	public static void main(String[] args) {
		
		TestSleepmethod t1=new TestSleepmethod();
		TestSleepmethod t2=new TestSleepmethod();
		
		t1.start();
		try {
			t1.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		t2.start();
		
	}

}
