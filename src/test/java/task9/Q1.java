package task9;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Q1 {

	public static void main(String[] args) throws Exception {
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.navigate().to( "https://www.google.com/");
		System.out.println("URL of current page is "+driver.getCurrentUrl());
		driver.navigate().refresh();
		Thread.sleep(3000);
		driver.close();
	}

}
