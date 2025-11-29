package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ActionClass {
	
	
	ChromeDriver driver;
	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();
		
	}
	@Test
	public void copypaste() {
		WebElement fullName=driver.findElement(By.xpath("//input[contains(@name,'name')]"));
		fullName.sendKeys("Surya Akhil");
		WebElement chooseId=driver.findElement(By.xpath("//input[contains(@name,'login')]"));
		Actions ob=new Actions(driver);
		ob.keyDown(fullName,Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL);
		ob.keyDown(fullName,Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL);
		ob.keyDown(chooseId,Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL);
		ob.perform();
		
		}
	

}
