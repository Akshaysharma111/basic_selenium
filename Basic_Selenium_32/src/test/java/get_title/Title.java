package get_title;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Title {

	public static void main(String[] args) {
		
		
		        WebDriver driver = new ChromeDriver();
		        
		        driver.get("https://www.instagram.com/");
		        
		        String title = driver.getTitle();  // Fetch the title
		        System.out.println("Page Title: " + title);  // Print the title

	}

}
