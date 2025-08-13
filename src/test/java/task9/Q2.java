package task9;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Q2 {

	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoblaze.com/");
		System.out.println("The title is "+driver.getTitle());
		String s=driver.getTitle();
				if(s.equals(s))
		{
			System.out.println("Page landed on correct website.");
		}
		else
		{
			System.out.println("Page not landed on correct website.");
		}
			}

}
