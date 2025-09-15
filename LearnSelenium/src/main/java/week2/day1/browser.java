package week2.day1;

public class browser {


	public String launchBrowser(String browserName)
	{
		System.out.println(browserName + "Browser launched successfully");
		return browserName;
	}
	public void loadUrl() 
	{
		System.out.println("Application url loaded successfully");
	}
	
	public static void main(String[] args) {
		browser obj1 = new browser();
		String value = obj1.launchBrowser("chrome");
		System.out.println("Returned Value is " + value);
		obj1.loadUrl();
	}
	
	

}
