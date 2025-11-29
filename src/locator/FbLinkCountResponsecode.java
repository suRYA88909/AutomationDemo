package locator;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FbLinkCountResponsecode {
	ChromeDriver driver;
	@Before
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com");
	}
	@Test
	public void Responsecode()throws Exception {
		List<WebElement>li=driver.findElements(By.tagName("a"));
	
		for(WebElement el:li) {
			String link=el.getAttribute("href");
			String linkText=el.getText();
			System.out.println(linkText+"------->"+link);
			
			URI ob=new URI(link);
			HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
			int responseCode=con.getResponseCode();
			System.out.println(responseCode);
			if(responseCode==200) {
				System.out.println(link+"---->is sucssful link");
			}
			else if(responseCode==404)
			{
				System.out.println("broken link");
			}
			else
				System.out.println("others");

				
			}
	}

		@After
		public void ts() {
			driver.close();
		}
	

}
		
	
