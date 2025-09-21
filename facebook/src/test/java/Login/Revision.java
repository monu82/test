package Login;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Revision {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver= new ChromeDriver(); 
		driver.get("https://www.myntra.com");
		driver.manage().window().maximize();
		WebElement po=driver.findElement(By.xpath("//a[@data-group='kids']"));
		Actions kl= new Actions(driver);
		kl.moveToElement(po).build().perform();
		kl.keyDown(Keys.TAB);
		kl.keyUp(Keys.TAB);
		kl.keyDown(Keys.TAB);
		kl.keyUp(Keys.TAB);
		kl.keyDown(Keys.TAB);
		kl.keyUp(Keys.TAB);
		kl.keyDown(Keys.TAB);
		kl.keyUp(Keys.TAB);
		kl.keyDown(Keys.TAB);
		kl.keyUp(Keys.TAB);
		kl.keyDown(Keys.TAB).click().build().perform();
		//kl.keyUp(Keys.TAB).click().build().perform();
		//kl.keyDown(Keys.TAB);
		//kl.keyUp(Keys.TAB);
		

	}

}
