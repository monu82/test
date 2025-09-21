package Login;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Taction {

	public static void main(String[] args) throws AWTException {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/hovers");
		WebElement lt=driver.findElement(By.xpath("//div[@id='content'] //div[2]//img[@src='/img/avatar-blank.jpg']"));
		Actions a=new Actions(driver);
		//a.moveToElement(lt).contextClick().keyDown(Keys.SHIFT).release().keyDown(Keys.ENTER).build().perform();	
		a.moveToElement(lt).sendKeys(Keys.CONTROL,"s");
		//a.sendKeys(Keys.CONTROL, "v").build().perform();		
		//driver.findElement(By.xpath("//a[@href='/users/2']")).click();
		//Robot rob=new Robot();
		//rob.keyPress(KeyEvent.VK_DOWN);
		//rob.keyPress(KeyEvent.VK_DOWN);
		//rob.keyPress(KeyEvent.VK_ENTER);
		//rob.keyRelease(KeyEvent.VK_ENTER);
		//rob.keyPress(KeyEvent.VK_ENTER);

	}

}
