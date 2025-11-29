package locator;


import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RediffLogoVerification {
	ChromeDriver driver;
	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");

}
	@Test
	public void logoverification() {
		WebElement logo=driver.findElement(By.xpath("//img[contains(@src,'rediff')]"));
		boolean logopresent=logo.isDisplayed();
		if(logopresent) {
			System.out.println("Logo is present");
		}
		else {
			System.out.println("Logo not present");
		}
	}
		
	}
