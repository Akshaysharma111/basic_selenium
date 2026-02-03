package open_empty_browser;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FristLineOfCode {
public static void main(String[] args)  {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	Thread.sleep(3000);
	driver.manage().window().minimize();
	//driver.close();
}
}
