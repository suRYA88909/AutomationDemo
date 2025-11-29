package locator;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkCount {
	ChromeDriver driver;
	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com");
	}
	@Test
	public void linkCount() {
		List<WebElement>li=driver.findElements(By.tagName("a"));
		int linkcount=li.size();
		System.out.println("Total no.of links present= "+linkcount);
		
		for(WebElement ele:li) {
			String link=ele.getAttribute("href");
			String linkText=ele.getText();
			System.out.println(linkText+"------->"+link);
		}
		
	}

}
