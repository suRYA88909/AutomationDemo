package locator;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class KeralaProperty {
	ChromeDriver driver;
	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		driver.manage().window().maximize();
	}
	@Test
	public void signup()throws Exception {
		driver.findElement(By.xpath("/html/body/div[3]/div/div/div/form/div[1]/input")).sendKeys("surya111@gmail.com");
		driver.findElement(By.xpath("/html/body/div[3]/div/div/div/form/div[2]/input")).sendKeys("surya@123");
		driver.findElement(By.xpath("/html/body/div[3]/div/div/div/form/input[2]")).click();
		Thread.sleep(2000);
		String a=driver.getCurrentUrl();
		String b="https://keralaproperty.in/member/myhome/";
		
		if(a.equalsIgnoreCase(b)) {
			System.out.println("Loggedin");
	
		}
		else {
			System.out.println("Not Loggedin");
		}
       driver.findElement(By.xpath("/html/body/header/div[2]/div/a[1]/img")).click();
		
		String txt=driver.getTitle();
		System.out.println(txt);
		WebElement c=driver.findElement(By.xpath("/html/body/div[3]/div/div/div/div[1]/form/div/div[1]/div[2]/div/select"));
		Select sls=new Select(c);
		sls.selectByValue("8");

		
		
	}
	@After
	public void end()
	{
		driver.close();
	}
	

}
