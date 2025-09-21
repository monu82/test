package Login;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Revisionflip {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.flipkart.com");
		driver.manage().window().maximize();
		WebElement to=driver.findElement(By.xpath("(//span[.='Fashion'])[2]"));
		Actions rt=new Actions(driver);
		rt.moveToElement(to).build().perform();
		WebElement ti=driver.findElement(By.linkText("Men's Casual Shirts"));
		rt.moveToElement(ti).click().build().perform();
		System.out.println(driver.getTitle());

	}

}
