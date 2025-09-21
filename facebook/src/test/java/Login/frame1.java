package Login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class frame1 {
	static WebDriver driver;
	@Test
	public void Btrigger()
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		System.out.println("Hi I am Frame1");
			
	}

	public static void main(String[] args) {
		frame1 to = new frame1();
		to.Btrigger();
		driver.findElement(By.id("email")).sendKeys("monu");
		driver.findElement(By.id("pass")).sendKeys("mon123");

	}

}
