package locator;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class ContainsRediff {
	ChromeDriver driver;
	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.navigate().to("https://mail.rediff.com/cgi-bin/login.cgi");
		driver.manage().window().maximize();
	}
	@Test
	public void RediffLogin() {
		driver.findElement(By.xpath("//*[contains(@id,'login1')]")).sendKeys("surya@gmail.com");
		driver.findElement(By.xpath("//*[contains(@name,'passwd')]")).sendKeys("surya@2310");
		driver.findElement(By.xpath("//*[contains(@name,'proceed')]")).click();
	}
	


}
