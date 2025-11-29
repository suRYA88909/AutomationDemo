package testngpkg;


import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TitleVerificationAssertionEbay {
	ChromeDriver driver;
	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://www.ebay.com/");
		driver.manage().window().maximize();

}
	@Test
	public void titleverification() {
	String expTitle="Electronics, Cars, Fashion, Collectibles & More | eBay ";
	String actTitle=driver.getTitle();	
	System.out.println(actTitle);
	Assert.assertEquals( expTitle, actTitle);
		
	}
	@Test
	public void logoverification() {
	boolean logo=driver.findElement(By.xpath("//*[@id=\"gh-logo\"]/g/path[2]")).isDisplayed();
		Assert.assertTrue(logo);
		
	}
		
	}
