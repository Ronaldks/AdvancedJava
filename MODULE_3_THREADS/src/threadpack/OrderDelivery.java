package threadpack;

class Order{
	String status;
	synchronized public void delivery(String status) {
		System.out.println(status);
		try {
			Thread.sleep(1000);
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
}


class ThreadOne extends Thread{
	Order o;
	
	ThreadOne(Order o){
		this.o=o;
	}
	public void run() {
		o.delivery("Order placed");
		o.delivery("Order packed");
		o.delivery("Order Dispatched");
	}
}


class ThreadTwo extends Thread{
	Order o;
	
	ThreadTwo(Order o){
		this.o=o;
	}
	public void run() {
		o.delivery("Out for Delivery");
		o.delivery("Delivered");
	}
}



public class OrderDelivery {

	public static void main(String[] args) throws InterruptedException {
		
		Order o1=new Order();
		
		ThreadOne t1=new ThreadOne(o1);
		ThreadTwo t2=new ThreadTwo(o1);
		
		t1.start();
		t1.join();
		t2.start();
		
		
	}

}
