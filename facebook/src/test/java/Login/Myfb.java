package Login;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Myfb {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver go=new ChromeDriver();
		go.get("https://www.facebook.com/login.php/");
		WebElement lgi=go.findElement(By.cssSelector("input[autocomplete*='username']"));
		WebElement ps=go.findElement(By.xpath("//input[contains(@aria-label,'Password')]"));
		WebElement lgb=go.findElement(By.name("login"));
		//WebElement sr=go.findElement(By.xpath("//label[contains(@class,'xla')]"));
				
		lgi.sendKeys("monusingh0002@gmail.com");
		ps.sendKeys("9570860850");
		lgb.click();
		//sr.click();
		WebElement src=go.findElement(By.xpath("//input[contains(@dir,'ltr')]"));
		//src.sendKeys("Mukesh");
		go.findElement(By.xpath("//input[contains(@dir,'ltr')]")).sendKeys("muk");
		List<WebElement> lnk=go.findElements(By.xpath("//span[contains(@style,'-webkit-box-orient')]"));
		Thread.sleep(3000);
		System.out.println(lnk.size());
		for(int i =0;i<lnk.size();i++)
		{
			System.out.println(lnk.get(i).getText());
		}
		

	}

}
