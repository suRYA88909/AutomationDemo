package locator;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RediffGenderProgram {

	ChromeDriver driver;
	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
		driver.manage().window().maximize();;
		
	}
	@Test
	public void selected() {
		WebElement a=driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[9]/div/label[2]"));
		if(a.isDisplayed()) {
			System.out.println("Gender selected");
		}
		else {
			System.out.println("Not selected");
			
		}
		}
}
	
	
		
	
		
		
	

