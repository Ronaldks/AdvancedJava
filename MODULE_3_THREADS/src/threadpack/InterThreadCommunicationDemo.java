package threadpack;

class Orderr{
	boolean ready=false;
	 
	synchronized void waitForOrderrr() {
		while(!ready) {
			System.out.println(Thread.currentThread().getName()+" "+"waiting for order....");
			try {
				wait();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		
		System.out.println(Thread.currentThread().getName()+" "+"Order Received....");
	}
	
	synchronized void prepareOrder() {

		System.out.println("Seller preparing the order....");
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		ready=true;
		System.out.println("Order prepared the order and ready ");
		notifyAll();

	}
}
//thread1
class Customeeer extends Thread{
	Orderr order;
	public Customeeer(Orderr order) {
		this.order=order;
	}
	@Override
	public void run() {
		order.waitForOrderrr();
	}
}

//thread2
class DeliveryPartner extends Thread{
	Orderr order;
	public DeliveryPartner(Orderr order) {
		this.order=order;
	}
	@Override
	public void run() {
		order.waitForOrderrr();
	}
}

//thread3

class Seller extends Thread{
	Orderr order;
	public Seller(Orderr order) {
		this.order=order;
	}
	public void run() {
		order.prepareOrder();
	}
}



public class InterThreadCommunicationDemo {

	public static void main(String[] args) throws InterruptedException {
		
		Orderr order=new Orderr();
		Customeeer c=new Customeeer(order);
		DeliveryPartner d=new DeliveryPartner(order);
		Seller s=new Seller(order);
		c.setName("Customer");
		d.setName("Delivery partner");
		s.setName("seller");
		c.start();
		d.start();
		Thread.sleep(1000);
		s.start();
		
	}

}
