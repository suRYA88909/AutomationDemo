package testngpkg;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TrivagoDatePicker {
ChromeDriver driver;

@BeforeTest
	public void setUp() {
		driver=new ChromeDriver();
		driver.get("https://www.trivago.in/en-GB?themeId=280&sem_keyword=trivago&sem_creativeid=736272492902&sem_matchtype=e&sem_network=g&sem_device=c&sem_placement=&sem_target=&sem_adposition=&sem_param1=&sem_param2=&sem_campaignid=12420289197&sem_adgroupid=117792998306&sem_targetid=kwd-5593367084&sem_location=9149272&cipc=br&cip=9119000005&gad_source=1&gad_campaignid=12420289197&gbraid=0AAAAAD6-gN85HCnasKdu4JrwifrmWPTK1&gclid=CjwKCAiAz_DIBhBJEiwAVH2XwEi0y6AHXNKfTfuGbqAazX78aUxOhQSt74MQ3WMVzlr8ZCchbZaT7BoCVkIQAvD_BwE");
		driver.manage().window().maximize();

}
	@Test
	public void datePick() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		driver.findElement(By.xpath("//*[@id=\"__next\"]/div[1]/div[2]/section[1]/div[2]/div/div/div/div/div/fieldset/button/span/span[2]/span[2]")).click();
		dateMethod("November 2025","25");
		outDateMethod("November 2025","27");
	}
	
	public void dateMethod(String expMYear, String expDate) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		while(true) {
			String monthYear= driver.findElement(By.xpath("//*[@id=\"__next\"]/div[1]/div[2]/section[1]/div[2]/div/div/div/div/div[2]/div/div/div/div[1]/div/div[1]/h3")).getText();
			if(monthYear.equals(expMYear)) {
				break;
			}
			else {
				driver.findElement(By.xpath("//*[@id=\"__next\"]/div[1]/div[2]/section[1]/div[2]/div/div/div/div/div[2]/div/div/div/div[1]/button[2]/span")).click();
			}
		}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

		List<WebElement>li= driver.findElements(By.cssSelector("button[data-testid^='valid-calendar-day']")); //from

		for(WebElement tmp:li) {
			String dateT=tmp.getText();
			if(dateT.equals(expDate)) {
				tmp.click();
				break;
			}
			
		}
	}
	public void outDateMethod(String outMonthYear, String outDate) {
		while(true) {
			String oMon= driver.findElement(By.xpath("button[data-testid^='valid-calendar-day']")).getText();
			if(oMon.equals(outMonthYear)) {
				break;
			}
			else {
				driver.findElement(By.xpath("//*[@id=\"__next\"]/div[1]/div[2]/section[1]/div[2]/div/div/div/div/div[2]/div/div/div/div[1]/button[2]/span")).click();
			}
		}
		List<WebElement>oli= driver.findElements(By.cssSelector("button[data-testid^='valid-calendar-day'")); //to

		for(WebElement otmp:oli) {
			String oDate=otmp.getText();
			if(oDate.equals(outDate)) {
				otmp.click();
				break;
			}
			
		}
		
	}

}

