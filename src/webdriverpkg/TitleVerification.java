package webdriverpkg;
import org.openqa.selenium.chrome.ChromeDriver;

public class TitleVerification {

	public static void main(String[] args) {
	ChromeDriver driver=new ChromeDriver();
	driver.get("https://www.google.com/");
	driver.manage().window().maximize();
	String pagesrc=driver.getPageSource();
	System.out.println(pagesrc);
	}
}