package testng;

		public class TestngSample {
			public  ChromeDriver	driver;
			@Test
			 public void loginPage() {
				 
				 	 driver = new ChromeDriver();
					 driver.manage().window().maximize();
					 driver.get("http://leaftaps.com/opentaps/control/main");
					 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
				  
			       }  
		}

	}

}
