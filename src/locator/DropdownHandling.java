package locator;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownHandling {
	
	ChromeDriver driver;
	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");


}
	@Test
public void logoverify() {
		WebElement day=driver.findElement(By.xpath("//*[contains(@name,'DOB_Day')]"));
		Select daydtls=new Select(day);
		daydtls.selectByVisibleText("23");
	
	WebElement month=driver.findElement(By.xpath("//*[contains(@name,'DOB_Month')]"));
	Select monthdtls=new Select(month);
	monthdtls.selectByVisibleText("OCT");
	
	WebElement year=driver.findElement(By.xpath("//*[contains(@name,'DOB_Year')]"));
			Select yeardtls=new Select(year);
			yeardtls.selectByVisibleText("2003");
	}
}