package threadpack;


class Restauranttt {
	boolean orderPlaced = false;
	boolean foodReady = false;
	boolean foodDeliverd=false;

	synchronized void customerPlaceOrder() {
		System.out.println("Customer placed the order!!");
		orderPlaced = true;
		notifyAll();

	}

	synchronized void WaiterTakesOrder() {
		while (!orderPlaced) {
			System.out.println("Waiter wating to take the order!!");
			try {
				wait();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		System.out.println("Waiter took the order!!");
		notifyAll();
	}

	synchronized void chefPreparefood() throws InterruptedException {
		while (!orderPlaced) {
			System.out.println("Chef waiting for order!!");
			try {
				wait();
			}catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		System.out.println("Chef started preparing the food");
		
		Thread.sleep(1000);
		foodReady=true;
		System.out.println("Chef prepared the food");
		notifyAll();
	}
	
	synchronized void waiterBringFood() {
		while(!foodReady) {
			try {
				wait();
			}catch(InterruptedException e) {
				e.printStackTrace();
			}
		}
		System.out.println("Waiter bring the food");
		foodDeliverd=true;
		notifyAll();
	}
	
	synchronized void customerEat() {
		while(!foodDeliverd) {
			try {
				wait();
			}catch(InterruptedException e) {
				e.printStackTrace();
			}
		}
		System.out.println("Customer ate the food!!");
		System.out.println("Customer left the restaurant");
	}
	
}

class Customerrr extends Thread {
	Restauranttt r;

	Customerrr(Restauranttt r) {
		this.r = r;
	}

	public void run() {
		r.customerPlaceOrder();
		r.customerEat();
	}
}

class Waiter extends Thread {
	Restauranttt r;

	Waiter(Restauranttt r) {
		this.r = r;
	}

	public void run() {
		r.WaiterTakesOrder();
		r.waiterBringFood();
		
	}
}

class Chef extends Thread {
	Restauranttt r;

	Chef(Restauranttt r) {
		this.r = r;
	}

	public void run() {
		try {
			r.chefPreparefood();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
}

public class CustomerWaiterChef {

	public static void main(String[] args) throws InterruptedException {

		Restauranttt r = new Restauranttt();

		Customerrr c1 = new Customerrr(r);
		Waiter w1 = new Waiter(r);
		Chef ch1 = new Chef(r);

		c1.start();

		w1.start();

		ch1.start();
	}

}
