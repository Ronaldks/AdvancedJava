package threadpack;

class FoodPrep extends Thread{
	public void run() {
		System.out.println("Restaurant is preparing your Food!!!");
		try {
			Thread.sleep(3000);
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("your Food is Ready!!!");
	}
}

class PickUp extends Thread{
	public void run() {
		System.out.println("Waiting for Pickup!!!!");
		try {
			Thread.sleep(2000);
		}catch (InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("Delivery Partner picked Up the food!!!");
		
		try {
			Thread.sleep(1000);
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
		
		System.out.println("Food is on your way!!!");
	}
}


public class FoodDelivery  {

	public static void main(String[] args) throws InterruptedException {
		FoodPrep f1=new FoodPrep();
		PickUp p1=new PickUp();
		
		f1.start();
		f1.join();
		p1.start();

	}

}
