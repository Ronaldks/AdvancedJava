package padipppack;

interface TransactionAlertInterface{
	void sendAlert(String message);
}



public class AnonymousInner {
	
	void withdraw(int amount,TransactionAlertInterface alert) {
		System.out.println("Rs: "+amount+" has been withdrawn.");
		alert.sendAlert("withdrawl of rs: "+amount+"completed");
	}

	public static void main(String[] args) {
		AnonymousInner atm=new AnonymousInner();
		atm.withdraw(1000, new TransactionAlertInterface() {
			
			@Override
			public void sendAlert(String message) {
				// TODO Auto-generated method stub
				System.out.println("ALERT: "+message);
				
			}
		});

	}

}
