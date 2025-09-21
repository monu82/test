package Login;

import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class usingXpath{

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		String url ="https://login.salesforce.com/?locale=in";
		driver.get(url);
		Scanner pg=new Scanner(System.in);
		System.out.println("Enter your Email Id");
		String K=pg.nextLine();
		Scanner b=new Scanner(System.in);
		System.out.println("Enter your Password");
		String r=b.nextLine();
		//String emai="Hello@gmail.com";
		//String pass="Admin123";
		//Using Xpath
		WebElement user= driver.findElement(By.xpath("//input[@type='email']"));
		WebElement pas=driver.findElement(By.xpath("//input[@type='password']"));
		WebElement checkbox=driver.findElement(By.xpath("//input[@type='checkbox']"));
		WebElement lgbutton=driver.findElement(By.xpath("//input[@type='submit']"));
		
		
		
		user.sendKeys(K);
		Thread.sleep(1000);
		pas.sendKeys(r);
		Thread.sleep(1000);
		checkbox.click();
		Thread.sleep(1000);	
		lgbutton.click();
		String error=driver.findElement(By.xpath("//div[@id='error']")).getText();
		System.out.println(error);
	}

}
