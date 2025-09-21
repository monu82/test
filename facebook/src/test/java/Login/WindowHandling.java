package Login;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class WindowHandling {

	public static void main(String[] args) throws InterruptedException, AWTException {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		WebElement sdr=driver.findElement(By.xpath("//a[@id='nav-link-accountList']"));
		Actions act=new Actions(driver);
		act.moveToElement(sdr).contextClick().build().perform();
		Thread.sleep(4000);
		Robot rob=new Robot();
		rob.keyPress(KeyEvent.VK_DOWN);
		rob.keyPress(KeyEvent.VK_DOWN);
		rob.keyRelease(KeyEvent.VK_DOWN);
		rob.keyPress(KeyEvent.VK_ENTER);
		rob.keyRelease(KeyEvent.VK_ENTER);
		Thread.sleep(4000);
		Set<String> mo=driver.getWindowHandles();
		Iterator<String>its=mo.iterator();
		String parent=its.next();
		String Child=its.next();
		System.out.println(parent +" " + Child);
		driver.switchTo().window(Child);
		System.out.println(driver.getTitle());
		Thread.sleep(4000);
		driver.switchTo().window(parent);
		System.out.println(driver.getTitle());
		Thread.sleep(2000);
		driver.switchTo().window(Child);  
		System.out.println(driver.getTitle());
	

	}

}
