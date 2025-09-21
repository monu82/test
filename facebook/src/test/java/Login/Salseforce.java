package Login;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Salseforce {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver test=new ChromeDriver();
		test.get("https://login.salesforce.com/");
		test.findElement(By.id("username")).sendKeys("Hello@gmail.com");
		test.findElement(By.name("pw")).sendKeys("13345");
		test.findElement(By.name("rememberUn")).click();
		test.findElement(By.cssSelector("input[id='Login']")).click();
		Thread.sleep(5000);
		test.navigate().back();
		test.findElement(By.linkText("Forgot Your Password?")).click();
		Thread.sleep(5000);
		test.navigate().back();
		test.navigate().refresh();
		test.findElement(By.xpath("//a[@id='mydomainLink']")).click();
		Thread.sleep(5000);
		test.navigate().refresh();
		test.navigate().back();
		test.findElement(By.cssSelector("a[id='signup_link']")).click();
		Thread.sleep(5000);
		test.navigate().refresh();
		test.navigate().back();
		//test.navigate().back();
		//test.findElement(By.xpath("//input[@id='mydomainLink']")).click();
		//Thread.sleep(5000);
		//test.findElement(By.partialLinkText("Use Custom D")).click();
		//test.navigate().back();
	}

}
