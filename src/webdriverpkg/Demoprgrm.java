package webdriverpkg;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demoprgrm {


	public static void main(String[] args) {
	
     //ChromeDriver


ChromeDriver driver=new ChromeDriver();//to open browser
driver.get("https://www.google.com/");//to launch/load application or url        
driver.manage().window().maximize();
driver.close();
driver.quit();

	}

}
