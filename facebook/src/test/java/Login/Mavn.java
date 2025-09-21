package Login;

import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Mavn {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver pox=new ChromeDriver();
		String url="https://login.salesforce.com/";
		pox.get(url);
		Scanner kjl=new Scanner(System.in);
		System.out.println(" Enter your Username");
		String msx=kjl.nextLine();
		
		Scanner ps=new Scanner(System.in);
		System.out.println(" Enter your Username");
		String mx=ps.nextLine();
		
		WebElement use=pox.findElement(By.xpath("//input[@type='email']"));
		WebElement pass=pox.findElement(By.xpath("//input[@type='password']")); 
		WebElement Check=pox.findElement(By.xpath("//input[@name='rememberUn']"));
		WebElement lgn=pox.findElement(By.xpath("//input[@type='submit']"));
		
		
		use.sendKeys(msx);
		Thread.sleep(2000);
		pass.sendKeys(mx);
		Thread.sleep(2000);
		Check.click();
		Thread.sleep(3000);
		lgn.click();
		String error=pox.findElement(By.xpath("//div[@aria-live='polite']")).getText();
		System.out.println(error);
	}

}
