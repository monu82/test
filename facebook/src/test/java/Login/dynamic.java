package Login;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class dynamic {

	public static void main(String[] args) throws InterruptedException {
			ChromeDriver driver=new ChromeDriver();
			driver.get("https://www.google.co.in");
			driver.manage().window().maximize();
			driver.findElement(By.className("gLFyf")).sendKeys("movi");
			Thread.sleep(3000);
			List<WebElement> googlelist = driver.findElements(By.className("lnnVSe"));
			Thread.sleep(3000);
			System.out.println(googlelist.size());
			for(int i=0;i<googlelist.size();i++)
			{
				System.out.println(googlelist.get(i).getText());
				//if(googlelist.get(i).getText().contains("name meaning"))
				//{
				 // googlelist.get(i).click();
				 // break;
				}
			//} 
			
			}


}
