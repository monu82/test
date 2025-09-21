 package Login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class regularxpath {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver test=new ChromeDriver();
		String url="https://login.salesforce.com/";
		test.get(url);
		WebElement Em= test.findElement(By.xpath("//input[contains(@id,'user')]"));
		WebElement ps=test.findElement(By.xpath("//input[contains(@type,'word')]"));
		WebElement ln=test.findElement(By.xpath("//input[contains(@type,'mit')]"));
		
		Em.sendKeys("abcd");
		Thread.sleep(2000);
		ps.sendKeys("bjrhbg");
		Thread.sleep(2000);
		ln.click();

	}

}
