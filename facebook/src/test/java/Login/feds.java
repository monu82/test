package Login;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class feds {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.ebay.com");
		driver.manage().window().maximize();
		driver.findElement(By.cssSelector("input[placeholder='Search for anything']")).sendKeys("apple watch");
		driver.findElement(By.cssSelector("input[type='submit']")).click();
		driver.findElement(By.cssSelector("input[aria-label='Apple Watch Series 6']")).click();
		driver.findElement(By.xpath("//li[@id='item3b7739a240'] //span[@role='heading']")).click();
		Set<String> mo=driver.getWindowHandles();
		Iterator<String>its=mo.iterator();
		String parent=its.next();
		String Child=its.next();
		//System.out.println(parent +" " + Child);
		driver.switchTo().window(Child);
		System.out.println(driver.getTitle());

	}

}
