package padipppack;

class Restaurant {

	boolean orderPlaced = false;
	boolean orderTaken = false;
	boolean foodPrepared = false;

	// customer placing the order

	public synchronized void CustomerOrder() {
		System.out.println("Customer is placing the order");

		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		orderPlaced = true;
		System.out.println("Customer has placed the order");
		notifyAll();
	}

	// waiter takes the order

	public synchronized void waiterTakesOrder() {
		try {
			while (!orderPlaced) {
				wait();
			}

		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("Waiter took the order");
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		orderTaken = true;
		System.out.println("Waiter has given the order to the chef");

		notifyAll();
	}

	public synchronized void chefPrepareOrder() {
		try {
			while (!orderTaken) {
				wait();
			}
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("Chef started preparing the order");
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		foodPrepared=true;
		System.out.println("Chef prepared the order");
		notifyAll();
	}
}

public class WaiterCustomer {

	public static void main(String[] args) {
		Restaurant r=new Restaurant();
		Thread Customerr=new Thread() {
			public void run() {
				r.CustomerOrder();
			}
		};
		
		Thread Waiter=new Thread() {
			public void run() {
				r.waiterTakesOrder();
			}
		};
		
		Thread Chef=new Thread() {
			public void run() {
				r.chefPrepareOrder();

			}
		};
		
		Customerr.start();
		Waiter.start();
		Chef.start();
		

	}

}
