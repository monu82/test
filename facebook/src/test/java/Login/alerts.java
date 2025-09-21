package Login;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class alerts {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stu
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//button[@onclick='jsAlert()']")).click();
		Thread.sleep(4000);
		driver.switchTo().alert().accept();
		System.out.println("Manage alart succesfully");
		
		driver.findElement(By.xpath("//button[@onclick='jsConfirm()']")).click();
		Thread.sleep(4000);
		driver.switchTo().alert().dismiss();
		System.out.println("Manage alart succesfully");
		
		driver.findElement(By.xpath("//button[@onclick='jsPrompt()']")).click();
		Thread.sleep(4000);
		driver.switchTo().alert().sendKeys("good");
		Thread.sleep(3000);
		driver.switchTo().alert().accept();
		System.out.println("Manage alart succesfully");


	}

}
