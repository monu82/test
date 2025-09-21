package facebook;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Passport 
{
	public static void main(String[]args) throws IOException
	{
	
 WebDriver driver=new ChromeDriver();
 driver.get("https://passportindia.gov.in/");
 driver.manage().window().maximize();
 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
 WebElement it=driver.findElement(By.id("dcdrLocation"));
 Select rp=new Select(it);
 rp.selectByIndex(3);
 Set<String> x=driver.getWindowHandles();
 Iterator<String>i=x.iterator();
 String parent=i.next();
 String child=i.next();
 driver.switchTo().window(child);
 
 WebElement ct=driver.findElement(By.id("cont"));
 Actions a= new Actions (driver);
 a.moveToElement(ct).build().perform();
 WebElement bt=driver.findElement(By.id("pass"));
 Actions o= new Actions (driver);
 o.moveToElement(bt).build().perform();
 //WebElement dt=driver.findElement(By.id("generalinfo"));
 //Actions on= new Actions (driver);
// o.moveToElement(dt).build().perform();
 WebElement mt=driver.findElement(By.id("rpo"));
 Actions cn= new Actions (driver);
 cn.moveToElement(mt).click().build().perform();
 //File snf=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
 //FileUtils.copyFile(snf, new File("C:\\Users\\Monu singh\\OneDrive\\Desktop\\sel\\scn1.png"));
 
 
}
 
}
