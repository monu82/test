package Login;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class login {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		driver.findElement(By.id("email")).sendKeys("test@gmail.com");
		driver.findElement(By.id("pass")).sendKeys("12345");
		Thread.sleep(3000);
		//driver.findElement(By.name("login")).click();
		driver.findElement(By.linkText("Create a Page")).click();
		driver.navigate().back();
		driver.findElement(By.partialLinkText("Forgotten pass")).click();
		Thread.sleep(4000);
		driver.navigate().back();
		driver.findElement(By.cssSelector("input[id='email']")).clear();
		Thread.sleep(2000);
		driver.findElement(By.cssSelector("input[name='email']")).sendKeys("Hello@gmail.com");
	}

}
 