package week4.day1;

public abstract class CanaraBank implements Payments {

	@Override
	public void cashOnDelivery() {
		System.out.println("This is cashOnDelivery from Interface");
		
	}

	@Override
	public void upiPayments() {
		System.out.println("This is upiPayments from Interface");
		
	}

	@Override
	public void cardPayments() {
		System.out.println("This is cardPayments from Interface");
		
	}

	@Override
	public void internetBanking() {
		System.out.println("This is internetBanking from Interface");
		
	}
	public abstract void recordPaymentDetails();	

}
