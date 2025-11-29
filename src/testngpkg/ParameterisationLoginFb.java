package testngpkg;



import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParameterisationLoginFb {
	ChromeDriver driver;
	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com");
	    driver.manage().window().maximize();
		
	}
	@Parameters({"username","password"})
	@Test
public void Fblogin(String username,String password) {
		

		

	}
}
