package testngpkg;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Screenshort {
ChromeDriver driver;
	
	@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("file:///C:/Users/SURYA/Desktop/site.html");
	}
	
	@Test
	public void screenShot() throws Exception {
		File c=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(c, new File("C:\\Users\\SURYA\\Pictures\\s\\ss.png"));
		
		WebElement buttn=driver.findElement(By.xpath("/html/body/input[1]"));
		File buttonImg= buttn.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(buttonImg, new File("./screenshot/buttknss.png"));
	}

}


