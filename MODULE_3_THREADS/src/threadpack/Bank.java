package threadpack;

class Custom{
	int amount=10000;
	
	synchronized void withdraw(int amount) {
		System.out.println("Going to withdraw");
		
		while(this.amount<amount) {
			System.out.println("Less balance cant withdraw, waiting for deposit");
			try {
				wait();
			}catch(InterruptedException e) {
				e.printStackTrace();
			}
		}
		this.amount-=amount;
		System.out.println("withdraw completed!!");
		System.out.println("Remaining balance: "+this.amount);
	}
	
	synchronized void deposit(int amount) {
		System.out.println("Going to deposit!!");
		this.amount+=amount;
		System.out.println("Deposit Completed!!!");
		System.out.println("Remaining balance: "+this.amount);
		notifyAll();
	}
}

class WithdrwaThread extends Thread{
	Custom c;
	WithdrwaThread(Custom c){
		this.c=c;
	}
	public void run() {
		c.withdraw(15000);
	}
}

class DepositThread extends Thread{
	Custom c;
	public DepositThread(Custom c) {
		this.c=c;
	}
	public void run() {
		c.deposit(20000);
	}
}
	

public class Bank {

	public static void main(String[] args) {
		Custom c=new Custom();
		
		WithdrwaThread w=new WithdrwaThread(c);
		DepositThread d=new DepositThread(c);
		
		w.start();
		d.start();
		
		
			
		}

	}
