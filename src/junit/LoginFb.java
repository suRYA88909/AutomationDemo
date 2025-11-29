package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginFb {

	ChromeDriver driver;
	
	@Before
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	}

	@Test
	public void loginFb() {
		driver.findElement(By.id("email")).sendKeys("abc@yopamil.com");
		driver.findElement(By.name("pass")).sendKeys("abc@1234");
		driver.findElement(By.name("login")).click();
	}
}
