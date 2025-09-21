package facebook;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class pagetitle {

	public static void main(String[] args) throws InterruptedException
	{
		String url="https://www.ajio.com/";
		WebDriver driver=new ChromeDriver();
		driver.get(url);
		Thread.sleep(10000);
		driver.manage().window().maximize();
		System.out.println(driver.getTitle());
		System.out.println("current url"+ " " +driver.getCurrentUrl());
		List<WebElement> link =driver.findElements(By.tagName("a"));
		System.out.println(link.size());
		for(int i=0;i<link.size();i++)
		{
			System.out.println(link.get(i).getText());
			System.out.println(link.get(i).getAttribute("href"));
		}
		

	}

}
