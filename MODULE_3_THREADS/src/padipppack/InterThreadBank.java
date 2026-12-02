package padipppack;

import threadpack.CustomerWaiterChef;

class customer{
	
	int amount=1000;
	
	synchronized void withdraw(int amount) {
		System.out.println("Going to withdraw!!!");
		
		if(this.amount<amount) {
			System.out.println("Insufficnet balance withdraw money");
			try {
				wait();
			}catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		this.amount-=amount;
		System.out.println("Withdraw compeletd!!!");
	}
	
	synchronized void deposit(int amount) {
		System.out.println("Going to deposit!!!");
		this.amount+=amount;
		System.out.println("Deposit Completed!!!");
		notify();
	}
}
public class InterThreadBank {

	public static void main(String[] args) {
		
		customer c=new customer();
		
		new Thread() {
			public void run() {
				c.withdraw(2000);
			}
		}.start();
		
		new Thread() {
			public void run() {
				c.deposit(10000);
			}
		}.start();
		
		
	}

}
