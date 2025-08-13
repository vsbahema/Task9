package task9;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Q3 {

	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
		driver.navigate().to("https://www.wikipedia.org/");
		driver.manage().window().maximize();
		driver.findElement(By.name("search")).sendKeys("Artificial Intelligence");
		driver.findElement(By.xpath("//i[text()='Search']")).click();
		driver.findElement(By.linkText("View history")).click();
		System.out.println(driver.getTitle());
		driver.close();
	}

}
