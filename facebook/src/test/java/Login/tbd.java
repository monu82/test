package Login;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class tbd {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver =new ChromeDriver();
        driver.get("https://www.facebook.com/");
        driver.manage().window().maximize();
        driver.findElement(By.className("inputtext")).sendKeys("abcd");
        driver.findElement(By.id("pass")).sendKeys("abcdyfh");
        driver.findElement(By.id("pass")).clear();
        driver.findElement(By.linkText("Create a Page")).click();
        driver.navigate().back();
        driver.findElement(By.partialLinkText("Forgotten pass")).click();
        Thread.sleep(5000);
        driver.navigate().back();

	}

}
