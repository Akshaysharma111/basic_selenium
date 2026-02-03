package working_with_window_method;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FullScreen {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		Thread.sleep(3000);//wait 3 seconds
		driver.manage().window().minimize();
		driver.manage().window().fullscreen();
	
	}

}
