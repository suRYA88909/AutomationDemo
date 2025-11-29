package junit;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginRediff {
	ChromeDriver driver;
	
	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		driver.manage().window().maximize();
		
	}
	@Test
	public void LoginRediffmail() {
		driver.findElement(By.id("login1")).sendKeys("abc@yopamail.com");
		driver.findElement(By.name("passwd")).sendKeys("abc@2345");
		driver.findElement(By.name("proceed")).click();
		
	}

}
