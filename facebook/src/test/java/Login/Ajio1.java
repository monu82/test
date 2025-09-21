package Login;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ajio1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.ajio.com/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@name='searchVal']")).sendKeys("shirt");
		Thread.sleep(5000);
		driver.findElement(By.cssSelector("button[type='submit']")).click();
		driver.findElement(By.cssSelector("span[aria-label='price']")).click();
		driver.findElement(By.cssSelector("label[class='facet-linkname facet-linkname-pricerange facet-linkname-Below Rs.500']")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//div[@aria-label='Checked Slim Fit Shirt with Patch Pocket']")).click();
		 Set<String> mo= driver.getWindowHandles();
		 Iterator<String>its=mo.iterator();
			String parent=its.next();
			String Child=its.next();
			System.out.println(parent +" " + Child);
			driver.switchTo().window(Child);
			Thread.sleep(3000); 
			driver.findElement(By.xpath("//div[@aria-label='Medium']")).click();
			
	}

}
