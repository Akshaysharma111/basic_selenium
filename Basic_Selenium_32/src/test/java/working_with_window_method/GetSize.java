package working_with_window_method;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetSize {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
	Dimension windowsize =driver.manage().window().getSize();  //get current window size
	System.out.println("window size is" +windowsize );
	System.out.println(windowsize.getWidth());
	System.out.println(windowsize.getHeight());
	 Point ref =driver.manage().window().getPosition();
	 System.out.println(ref );
		

	}

}
