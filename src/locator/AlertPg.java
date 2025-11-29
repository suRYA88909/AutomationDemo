package locator;


import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertPg {
	ChromeDriver driver;
	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("file:///C:/Users/HP/Desktop/Alert.html");
		driver.manage().window().maximize();

}
	@Test
	public void alertHandling() throws Exception{
		WebElement displayButton=driver.findElement(By.xpath("/html/body/input[1]"));
		displayButton.click();
		Thread.sleep(3000);
		Alert a= driver.switchTo().alert();
		a.accept();
		
	    WebElement firstname=driver.findElement(By.xpath("/html/body/input[2]"));
		firstname.sendKeys("Surya");
		
		WebElement lastname=driver.findElement(By.xpath("/html/body/input[3]"));
		lastname.sendKeys("T Binu");
	}
		
	}
	
