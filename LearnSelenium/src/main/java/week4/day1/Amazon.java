package week4.day1;

public class Amazon extends CanaraBank {
	public void recordPaymentDetails()
	{
		System.out.println("This is recordPaymentDetails from Abstract method");
	}
	
	public void cashOnDelivery()
	{
		super.cashOnDelivery();
		System.out.println("This is cashOnDelivery from Abstract method");
	}

	public static void main(String[] args) {
		Amazon obj1 = new Amazon();
		obj1.recordPaymentDetails();
		obj1.cashOnDelivery();
		obj1.upiPayments();
		obj1.cardPayments();
		obj1.internetBanking();
	}

}
