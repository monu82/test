package Login;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amzonlist {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver pro=new ChromeDriver();
		pro.get("https://www.google.co.in/");
		pro.findElement(By.className("gLFyf")).sendKeys("ruhi"); 
		Thread.sleep(3000);

		//pro.findElement(By.id("APjFqb")).sendKeys("mon");
		List<WebElement> googlelist = pro.findElements(By.className("InnVSe")); Thread.sleep(3000);

		//List<WebElement> Ggl=pro.findElements(By.cssSelector("div[class='lnnVSe']"));
		System.out.println(googlelist.size());
		
		for(int i=0;i<googlelist.size();i++)
		{
			System.out.println(googlelist.get(i).getText());
		if(googlelist.get(i).getText().contains("mon"))
		{
			googlelist.get(i).click();
		}
		}
	}
	

}
	
		
	
	


