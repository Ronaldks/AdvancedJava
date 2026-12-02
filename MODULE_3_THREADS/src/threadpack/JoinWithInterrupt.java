package threadpack;

public class JoinWithInterrupt extends Thread {

	@Override
	public void run() {
		System.out.println("Restaurant Started Preparing Food.....");

		try {
			Thread.sleep(10000);
			System.out.println("Food is Ready");
		} catch (InterruptedException e) {
			System.out.println("Order Cancelled");
		}
	}

	public static void main(String[] args) throws InterruptedException {
		JoinWithInterrupt food = new JoinWithInterrupt();
		food.start();

		Thread.sleep(3000);

		System.out.println("Customer Cancelled Order.");
		food.interrupt();

		food.join();
		System.out.println("Order Processing Complete");
	}

}