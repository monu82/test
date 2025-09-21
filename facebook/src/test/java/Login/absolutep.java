package Login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class absolutep{

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver pox=new ChromeDriver();
		String url="https://www.facebook.com/";
		pox.get(url);
		pox.manage().window().maximize();
		WebElement msd=pox.findElement(By.xpath("/html/body/div/div/div/div/div/div/div[2]/div/div/form/div/div/input"));
		WebElement psd=pox.findElement(By.xpath("/html/body/div/div/div/div/div/div/div[2]/div/div/form/div/div[2]/div/input"));
		WebElement lgn=pox.findElement(By.xpath("/html/body/div/div/div/div/div/div/div[2]/div/div/form/div[2]/button"));
		
		msd.sendKeys("Hello@12");
		Thread.sleep(2000);
		psd.sendKeys("12545");
		Thread.sleep(2000);
		lgn.click();
	}

}
