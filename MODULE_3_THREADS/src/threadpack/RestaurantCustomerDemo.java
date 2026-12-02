package threadpack;





class Restaurant extends Thread{
	
	public void run() {
		System.out.println("Restaurant started preparing your food!!!!");
		try {
			Thread.sleep(10000);
		}catch(InterruptedException e) {
			System.out.println("Order cancelled!!!");
		}
		System.out.println("Restaurant has prepared your food!!!");
	}
	
}

class Customer extends Thread{
	public void run() {
		System.out.println("Food is on your way!!!");
		try {
			Thread.sleep(6000);
		}catch(InterruptedException e) {
			System.out.println("customer has cancelled the order!!!");
		}
		System.out.println("order delivered!!");
	}
}

public class RestaurantCustomerDemo {

	public static void main(String[] args) throws InterruptedException {
		
		Restaurant r1=new Restaurant();
		Customer c1=new Customer();
		r1.start();
		r1.join();
		c1.start();
		
		
	}

}
