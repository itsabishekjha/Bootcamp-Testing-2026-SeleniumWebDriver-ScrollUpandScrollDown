package scrollupanddown;

import org.testng.annotations.Test;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollDemo {

	WebDriver driver;
	String url = "https://www.easemytrip.com/";
	
	@Test
	public void Test() throws Exception {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(url);
		((JavascriptExecutor)driver).executeScript("scroll(0,1200)");
		Thread.sleep(3000);
		((JavascriptExecutor)driver).executeScript("scroll(0,-1000)");
		driver.quit();
	}
	
}
