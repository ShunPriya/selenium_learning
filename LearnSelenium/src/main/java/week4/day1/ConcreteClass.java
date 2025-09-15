package week4.day1;

public class ConcreteClass implements DatabseConnection {

	@Override
	public void connect() {
		System.out.println("Connect executed from Concrete Class");
		
	}

	@Override
	public void disconnect() {
		System.out.println("disconnect executed from Concrete Class");
				
	}

	@Override
	public void executeUpdate() {
		System.out.println("executeUpdate executed from Concrete Class");
			
	}
	
	public static void main(String[] args) {
		ConcreteClass obj1 = new ConcreteClass();
		obj1.connect();
		obj1.disconnect();
		obj1.executeUpdate();
	}

}
